public class PartiallyOldClass {
    @DeprecatedEx(message = "Замените на safe()")
    private void dangerous() {}

    public void safe() {}
}
