package com.consulta.config;

public class DataSourceContextHolder {

    private static final ThreadLocal<String> CONTEXT = new ThreadLocal<>();

    public static void setBranchContext(String branchContext) {
        CONTEXT.set(branchContext);
    }

    public static String getBranchContext() {
        return CONTEXT.get();
    }

    public static void clearBranchContext() {
        CONTEXT.remove();
    }
}
