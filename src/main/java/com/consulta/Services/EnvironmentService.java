package com.consulta.Services;

import com.consulta.config.DataSourceContextHolder;
import org.springframework.stereotype.Service;

@Service
public class EnvironmentService {

    public void setEnvironment(String env) {
        DataSourceContextHolder.setBranchContext(env);
    }

    public String getCurrentEnvironment() {
        String currentEnv = DataSourceContextHolder.getBranchContext();
        return currentEnv != null ? currentEnv : "prueba"; // Default to prueba
    }

    public void clearEnvironment() {
        DataSourceContextHolder.clearBranchContext();
    }
}
