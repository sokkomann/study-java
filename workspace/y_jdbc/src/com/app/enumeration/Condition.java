package com.app.enumeration;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum Condition {
   ALIVE("alive"), DEAD("dead");
   
   private final String value;
   private static final Map<String, Condition> CONDITION_MAP = 
         Stream.of(Condition.values()).collect(Collectors.toMap(Condition::getValue, Function.identity()));

   private Condition(String value) {
      this.value = value;
   }

   public String getValue() {
      return value;
   }
   
   @Override
   public String toString() {
      return value;
   }
   
   public static Condition getEnum(String value) {
      return CONDITION_MAP.get(value);
   }
}
