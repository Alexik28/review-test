class Demo {
    void check(String role) {
        try {
            save();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (role == "OWNER") { save(); save(); save(); }
        if (role == "ADMIN") save();
        if (role == "ADMIN") save();
    }

    private void save() {}
}
