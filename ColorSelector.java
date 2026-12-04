import java.util.Random;
import java.awt.Color;

/** Generates and converts random shades of green. */
public class ColorSelector {
  // Keep generated colors in the lower, green portion of the HSB hue range.
  private static final float MIN_GREEN_HUE = 0.25f;
  private static final float GREEN_HUE_RANGE = 0.17f;

  // Require moderate-to-full saturation so colors remain visibly green.
  private static final float MIN_GREEN_SAT = 0.5f;
  private static final float GREEN_SAT_RANGE = 0.5f;

  // Use moderate-to-full brightness for readable, visible shades.
  private static final float MIN_GREEN_BRIGHT = 0.6f;
  private static final float GREEN_BRIGHT_RANGE = 0.4f;

  // Reuse one random-number generator for every generated component.
  private final Random random = new Random();

  /** Returns a random hue from within the configured green range. */
  private float generateHue() {
    return MIN_GREEN_HUE + random.nextFloat() * GREEN_HUE_RANGE;
  }

  /** Returns a random saturation while keeping the color saturated enough. */
  private float generateSaturation() {
    return MIN_GREEN_SAT + random.nextFloat() * GREEN_SAT_RANGE;
  }

  /** Returns a random brightness from within the configured range. */
  private float generateBrightness() {
    return MIN_GREEN_BRIGHT + random.nextFloat() * GREEN_BRIGHT_RANGE;
  }

  /** Creates a random green Color from HSB values. */
  public Color generateGreen() {
    return Color.getHSBColor(
        generateHue(),
        generateSaturation(),
        generateBrightness());
  }

  /** Converts a Color into a six-digit hexadecimal RGB string. */
  public String toHex(Color color) {
    return String.format("#%02X%02X%02X",
        color.getRed(), color.getGreen(), color.getBlue());
  }
}