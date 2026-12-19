package com.tencent.component.utils;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Pack<E> implements Serializable {
    private static final long serialVersionUID = -2313525078625494026L;
    private HashMap<E, Object> mMap;

    public Pack() {
        this.mMap = new HashMap();
    }

    public Pack(Pack<E> r2) {
        HashMap<E, Object> r0 = new HashMap();
        this.mMap = r0;
        r0.putAll(r2.mMap);
    }

    private void typeWarning(E r7, Object r8, String r9, ClassCastException r10) {
        typeWarning(r7, r8, r9, "<null>", r10);
    }

    private void typeWarning(E r3, Object r4, String r5, Object r6, ClassCastException r7) {
        d.l("Pack", "Key " + r3 + " expected " + r5 + " but value was a " + r4.getClass().getName() + ".  The default value " + r6 + " was returned.");
        d.m("Pack", "Attempt to cast generated internal exception:", r7);
    }

    public void clear() {
        this.mMap.clear();
    }

    public boolean contains(E r2) {
        return this.mMap.containsKey(r2);
    }

    public Object get(E r2) {
        return this.mMap.get(r2);
    }

    public boolean getBoolean(E r8, boolean r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Boolean) r3).booleanValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Boolean", Boolean.valueOf(r9), e);
        return r9;
    }

    public boolean[] getBooleanArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (boolean[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "boolean[]", e);
        return null;
    }

    public byte getByte(E r8, byte r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Byte) r3).byteValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Byte", Byte.valueOf(r9), e);
        return r9;
    }

    public byte[] getByteArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (byte[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "byte[]", e);
        return null;
    }

    public char getChar(E r8, char r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Character) r3).charValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Character", Character.valueOf(r9), e);
        return r9;
    }

    public char[] getCharArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (char[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "char[]", e);
        return null;
    }

    public CharSequence getCharSequence(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (CharSequence) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "CharSequence", e);
        return null;
    }

    public CharSequence[] getCharSequenceArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (CharSequence[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "CharSequence[]", e);
        return null;
    }

    public double getDouble(E r8, double r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Double) r3).doubleValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Double", Double.valueOf(r9), e);
        return r9;
    }

    public double[] getDoubleArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (double[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "double[]", e);
        return null;
    }

    public float getFloat(E r8, float r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Float) r3).floatValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Float", Float.valueOf(r9), e);
        return r9;
    }

    public float[] getFloatArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (float[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "float[]", e);
        return null;
    }

    public int getInt(E r8, int r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Integer) r3).intValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Integer", Integer.valueOf(r9), e);
        return r9;
    }

    public int[] getIntArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (int[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "int[]", e);
        return null;
    }

    public long getLong(E r8, long r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Long) r3).longValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Long", Long.valueOf(r9), e);
        return r9;
    }

    public long[] getLongArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (long[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "long[]", e);
        return null;
    }

    protected final Map<E, Object> getMap() {
        return this.mMap;
    }

    public short getShort(E r8, short r9) {
        Object r3 = this.mMap.get(r8);
        if (r3 != null) goto L10;
        return r9;
    L10:
        return ((Short) r3).shortValue();
    L7:
        e = move-exception;
        typeWarning(r8, r3, "Short", Short.valueOf(r9), e);
        return r9;
    }

    public String getString(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (String) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "String", e);
        return null;
    }

    public String[] getStringArray(E r5) {
        Object r0 = this.mMap.get(r5);
        if (r0 != null) goto L10;
        return null;
    L10:
        return (String[]) r0;
    L7:
        e = move-exception;
        typeWarning(r5, r0, "String[]", e);
        return null;
    }

    public void put(E r2, Object r3) {
        this.mMap.put(r2, r3);
    }

    public void putAll(Pack<E> r2) {
        this.mMap.putAll(r2.mMap);
    }

    public void putBoolean(E r2, boolean r3) {
        this.mMap.put(r2, Boolean.valueOf(r3));
    }

    public void putBooleanArray(E r2, boolean[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putByte(E r2, byte r3) {
        this.mMap.put(r2, Byte.valueOf(r3));
    }

    public void putByteArray(E r2, byte[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putChar(E r2, char r3) {
        this.mMap.put(r2, Character.valueOf(r3));
    }

    public void putCharArray(E r2, char[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putCharSequence(E r2, CharSequence r3) {
        this.mMap.put(r2, r3);
    }

    public void putCharSequenceArray(E r2, CharSequence[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putDouble(E r2, double r3) {
        this.mMap.put(r2, Double.valueOf(r3));
    }

    public void putDoubleArray(E r2, double[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putFloat(E r2, float r3) {
        this.mMap.put(r2, Float.valueOf(r3));
    }

    public void putFloatArray(E r2, float[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putInt(E r2, int r3) {
        this.mMap.put(r2, Integer.valueOf(r3));
    }

    public void putIntArray(E r2, int[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putLong(E r2, long r3) {
        this.mMap.put(r2, Long.valueOf(r3));
    }

    public void putLongArray(E r2, long[] r3) {
        this.mMap.put(r2, r3);
    }

    protected final void putMap(Map<E, Object> r2) {
        if (r2 == null) goto L5;
        this.mMap.putAll(r2);
        return;
    }

    public void putShort(E r2, short r3) {
        this.mMap.put(r2, Short.valueOf(r3));
    }

    public void putShortArray(E r2, short[] r3) {
        this.mMap.put(r2, r3);
    }

    public void putString(E r2, String r3) {
        this.mMap.put(r2, r3);
    }

    public void putStringArray(E r2, String[] r3) {
        this.mMap.put(r2, r3);
    }
}
