/*
1) валидация возраста для продажи алкоголя
2) валидация кол-ва алкоголя в крови человека
3) валидация возраста человека для прохода в клуб
 */
public class ValidationUtils {
    public static float ALCOHOL_NORM = 0.1f;

    public static boolean canBuyAlcohol(int age) {
//        getClassInfo();
        return age >= 18;
    }

    public static boolean canDriveCar(float alcoholCount) {
        return alcoholCount >= ALCOHOL_NORM;
    }

    public void getClassInfo() {
        canBuyAlcohol(1);
    }
}
