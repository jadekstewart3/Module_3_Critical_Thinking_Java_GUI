import java.util.Random;
import java.awt.Color;

public class ColorSelector {
  private static final float MIN_GREEN_HUE = 0.25f;
  private static final float GREEN_HUE_RANGE = 0.17f;
  private static final float MIN_GREEN_SAT = 0.5f;
  private static final float GREEN_SAT_RANGE = 0.5f;
  private static final float MIN_GREEN_BRIGHT = 0.6f;
  private static final float GREEN_BRIGHT_RANGE = 0.4f;

  private final Random random = new Random();

  private float generateHue(){
    return MIN_GREEN_HUE + random.nextFloat() * GREEN_HUE_RANGE;
  }

  private float generateSaturation(){
    return MIN_GREEN_SAT + random.nextFloat() * GREEN_SAT_RANGE;
  }

  private float generateBrightness(){
    return MIN_GREEN_BRIGHT + random.nextFloat() * GREEN_BRIGHT_RANGE;
  }

  public Color generateGreen(){
    return Color.getHSBColor(
      generateHue(),
      generateSaturation(),
      generateBrightness()
    );
  }

  public String toHex(Color color){
    return String.format("#%02X%02X%02X",
      color.getRed(), color.getGreen(), color.getBlue());
  }
}