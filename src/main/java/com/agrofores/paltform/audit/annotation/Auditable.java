package com.agrofores.paltform.audit.annotation;

import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditable {

    AuditAction action();

    AuditModule module();

    String description() default "";
}
