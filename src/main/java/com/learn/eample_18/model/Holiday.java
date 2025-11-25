package com.learn.eample_18.model;

import lombok.Data;

@Data
public class Holiday {
    
    public final String day;
    public final String reason;
    public final Type type;

   
    public enum Type {
        PUBLIC_HOLIDAY,
        OPTIONAL_HOLIDAY,
        OBSERVANCE
    }

    
}
