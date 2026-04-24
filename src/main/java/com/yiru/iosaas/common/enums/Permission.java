package com.yiru.iosaas.enums;

public enum Permission {
    USER_READ("用户查看", "查看用户信息"),
    USER_WRITE("用户编辑", "编辑用户信息"),
    USER_DELETE("用户删除", "删除用户"),
    
    DATA_READ("数据查看", "查看车载数据"),
    DATA_WRITE("数据编辑", "编辑车载数据"),
    DATA_DELETE("数据删除", "删除车载数据"),
    DATA_EXPORT("数据导出", "导出车载数据"),
    
    SYS_CONFIG("系统配置", "配置系统参数"),
    SYS_MONITOR("系统监控", "监控系统状态"),
    SYS_LOG("系统日志", "查看系统日志");
    
    private final String name;
    private final String description;
    
    Permission(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
}