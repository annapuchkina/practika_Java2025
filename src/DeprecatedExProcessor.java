public final class DeprecatedExProcessor {

    private DeprecatedExProcessor() {}

    public static void process(Class<?> clazz) {
        if (clazz.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx ann = clazz.getAnnotation(DeprecatedEx.class);
            System.out.printf("! класс '%s' устарел – альтернатива: '%s'%n",
                    clazz.getSimpleName(), ann.message());
        }

        for (var m : clazz.getDeclaredMethods()) {
            if (m.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx ann = m.getAnnotation(DeprecatedEx.class);
                System.out.printf("! метод '%s' устарел – альтернатива: '%s'%n",
                        m.getName(), ann.message());
            }
        }
    }
}
