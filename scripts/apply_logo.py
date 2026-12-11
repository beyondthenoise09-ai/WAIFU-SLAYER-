#!/usr/bin/env python3
"""
Losslessly slices an official WAIFU SLAYER logo image into all Android
launcher icon densities (mdpi..xxxhdpi), adaptive icon foreground/monochrome,
and in-app drawable-nodpi/waifu_slayer_logo.png.

Usage:
    python3 scripts/apply_logo.py path/to/IMG_20261211_113736_616.jpg
"""
import os
import sys
from PIL import Image, ImageDraw

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(ROOT, "app", "src", "main", "res")

MIPMAP_SIZES = {
    "mipmap-mdpi": 48,
    "mipmap-hdpi": 72,
    "mipmap-xhdpi": 96,
    "mipmap-xxhdpi": 144,
    "mipmap-xxxhdpi": 192,
}

ADAPTIVE_FG_SIZES = {
    "mipmap-mdpi": 108,
    "mipmap-hdpi": 162,
    "mipmap-xhdpi": 216,
    "mipmap-xxhdpi": 324,
    "mipmap-xxxhdpi": 432,
}


def make_round_icon(img: Image.Image, size: int) -> Image.Image:
    resized = img.resize((size, size), Image.Resampling.LANCZOS).convert("RGBA")
    mask = Image.new("L", (size, size), 0)
    draw = ImageDraw.Draw(mask)
    draw.ellipse((0, 0, size - 1, size - 1), fill=255)
    out = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    out.paste(resized, (0, 0), mask)
    return out


def make_adaptive_foreground(img: Image.Image, canvas_size: int) -> Image.Image:
    # Place logo in the 66% safe zone of the 108dp adaptive icon canvas
    safe_size = int(canvas_size * 0.68)
    resized = img.resize((safe_size, safe_size), Image.Resampling.LANCZOS).convert("RGBA")
    canvas = Image.new("RGBA", (canvas_size, canvas_size), (0, 0, 0, 0))
    offset = (canvas_size - safe_size) // 2
    canvas.paste(resized, (offset, offset), resized)
    return canvas


def main():
    if len(sys.argv) < 2:
        print("Usage: python3 scripts/apply_logo.py <logo_image_path>")
        sys.exit(1)

    src_path = sys.argv[1]
    img = Image.open(src_path).convert("RGBA")

    # Center-crop to square if needed
    w, h = img.size
    if w != h:
        side = min(w, h)
        left = (w - side) // 2
        top = (h - side) // 2
        img = img.crop((left, top, left + side, top + side))

    # High-res in-app logo and Play Store icon
    nodpi_dir = os.path.join(RES, "drawable-nodpi")
    os.makedirs(nodpi_dir, exist_ok=True)
    logo_512 = img.resize((512, 512), Image.Resampling.LANCZOS)
    logo_512.save(os.path.join(nodpi_dir, "waifu_slayer_logo.png"), "PNG")
    logo_512.save(os.path.join(ROOT, "app", "src", "main", "ic_launcher-playstore.png"), "PNG")

    for folder, size in MIPMAP_SIZES.items():
        out_dir = os.path.join(RES, folder)
        os.makedirs(out_dir, exist_ok=True)
        img.resize((size, size), Image.Resampling.LANCZOS).save(
            os.path.join(out_dir, "ic_launcher.png"), "PNG"
        )
        make_round_icon(img, size).save(
            os.path.join(out_dir, "ic_launcher_round.png"), "PNG"
        )

    for folder, size in ADAPTIVE_FG_SIZES.items():
        out_dir = os.path.join(RES, folder)
        os.makedirs(out_dir, exist_ok=True)
        fg = make_adaptive_foreground(img, size)
        fg.save(os.path.join(out_dir, "ic_launcher_foreground.png"), "PNG")
        fg.convert("LA").convert("RGBA").save(
            os.path.join(out_dir, "ic_launcher_monochrome.png"), "PNG"
        )

    print("Successfully applied WAIFU SLAYER logo to all mipmap & drawable resources.")


if __name__ == "__main__":
    main()
