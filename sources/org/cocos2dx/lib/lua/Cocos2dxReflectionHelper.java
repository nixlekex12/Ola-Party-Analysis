package org.cocos2dx.lib.lua;

import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxReflectionHelper {
    public Cocos2dxReflectionHelper() {
    }

    public static <T> T getConstantValue(Class r4, String r5) {
        return (T) r4.getDeclaredField(r5).get(null);
    L8:
        StringBuilder r6 = new StringBuilder();
        r6.append(r5);
        r5 = " is not accessible";
    L9:
        r6.append(r5);
        String r7 = r6.toString();
    L11:
        Log.e("error", r7);
        return null;
    L6:
        r6 = new StringBuilder();
        String r2 = "arguments error when get ";
    L7:
        r6.append(r2);
    L10:
        r7 = "can not find " + r5 + " in " + r4.getName();
    L5:
        r6 = new StringBuilder();
        r2 = "can not get constant";
        goto L7
    }

    public static <T> T invokeInstanceMethod(Object r2, String r3, Class[] r4, Object[] r5) {
        Class<?> r1 = r2.getClass();
        return (T) r1.getMethod(r3, r4).invoke(r2, r5);
    L8:
        StringBuilder r6 = new StringBuilder();
        r6.append(r3);
        r3 = " is not accessible";
    L10:
        r6.append(r3);
        Log.e("error", r6.toString());
        return null;
    L6:
        r6 = new StringBuilder();
        String r7 = "arguments are error when invoking ";
    L7:
        r6.append(r7);
    L9:
        r6 = new StringBuilder();
        r6.append("can not find ");
        r6.append(r3);
        r6.append(" in ");
        r3 = r1.getName();
    L5:
        r6 = new StringBuilder();
        r7 = "an exception was thrown by the invoked method when invoking ";
        goto L7
    }
}
