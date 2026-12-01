package com.fatal.modules;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class ButterflyKnifeViewModel {
    public boolean enabled = false;
    private float angle = 0;

    public void applyTransform(MatrixStack matrices) {
        if (!enabled) return;
        angle = (angle + 8f) % 360f;
        matrices.translate(0.4, -0.3, -0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));
        matrices.sc
cd ~/fatal
git add .
git commit -m "fix all modules"
git push

cd ~/fatal

rm -f src/main/java/com/fatal/FatalClient.java
rm -f src/main/java/com/fatal/modules/ButterflyKnifeViewModel.java

cat > src/main/java/com/fatal/modules/ButterflyKnifeViewModel.java << 'EOF'
package com.fatal.modules;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
public class ButterflyKnifeViewModel {
    public boolean enabled = false;
    private float angle = 0;
    public void applyTransform(MatrixStack matrices) {
        if (!enabled) return;
        angle = (angle + 8f) % 360f;
        matrices.translate(0.4, -0.3, -0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));
        matrices.scale(0.6f, 0.6f, 0.6f);
    }
}
