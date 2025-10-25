@DeprecatedEx(message = "Используйте NewClass")
public class OldClass {
    public void stillOk() {}

    @DeprecatedEx(message = "Вместо этого вызовите newMethod()")
    public void oldMethod() {}
}