package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public abstract class FastJsonResponse {

    @VisibleForTesting
    @SafeParcelable.Class(creator = "FieldCreator")
    @ShowFirstParty
    @KeepForSdk
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = null;

        @SafeParcelable.Field(getter = "getTypeIn", id = 2)
        protected final int zaa;

        @SafeParcelable.Field(getter = "isTypeInArray", id = 3)
        protected final boolean zab;

        @SafeParcelable.Field(getter = "getTypeOut", id = 4)
        protected final int zac;

        @SafeParcelable.Field(getter = "isTypeOutArray", id = 5)
        protected final boolean zad;

        @NonNull
        @SafeParcelable.Field(getter = "getOutputFieldName", id = 6)
        protected final String zae;

        @SafeParcelable.Field(getter = "getSafeParcelableFieldId", id = 7)
        protected final int zaf;

        @Nullable
        protected final Class zag;

        @Nullable
        @SafeParcelable.Field(getter = "getConcreteTypeName", id = 8)
        protected final String zah;

        @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
        private final int zai;
        private zan zaj;

        @Nullable
        @SafeParcelable.Field(getter = "getWrappedConverter", id = 9, type = "com.google.android.gms.common.server.converter.ConverterWrapper")
        private final FieldConverter zak;

        static {
            CREATOR = new zaj();
        }

        @SafeParcelable.Constructor
        Field(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) int r2, @SafeParcelable.Param(id = 3) boolean r3, @SafeParcelable.Param(id = 4) int r4, @SafeParcelable.Param(id = 5) boolean r5, @SafeParcelable.Param(id = 6) String r6, @SafeParcelable.Param(id = 7) int r7, @Nullable @SafeParcelable.Param(id = 8) String r8, @Nullable @SafeParcelable.Param(id = 9) com.google.android.gms.common.server.converter.zaa r9) {
            this.zai = r1;
            this.zaa = r2;
            this.zab = r3;
            this.zac = r4;
            this.zad = r5;
            this.zae = r6;
            this.zaf = r7;
            if (r8 != null) goto L5;
            this.zag = null;
            this.zah = null;
        L6:
            if (r9 != null) goto L9;
            this.zak = null;
            return;
        L9:
            this.zak = r9.zab();
            return;
        L5:
            this.zag = SafeParcelResponse.class;
            this.zah = r8;
            goto L6
        }

        protected Field(int r2, boolean r3, int r4, boolean r5, @NonNull String r6, int r7, @Nullable Class r8, @Nullable FieldConverter r9) {
            this.zai = 1;
            this.zaa = r2;
            this.zab = r3;
            this.zac = r4;
            this.zad = r5;
            this.zae = r6;
            this.zaf = r7;
            this.zag = r8;
            if (r8 != null) goto L5;
            String r10 = null;
        L6:
            this.zah = r10;
            this.zak = r9;
            return;
        L5:
            r10 = r8.getCanonicalName();
            goto L6
        }

        @NonNull
        @VisibleForTesting
        @KeepForSdk
        public static Field<byte[], byte[]> forBase64(@NonNull String r10, int r11) {
            return new Field(8, false, 8, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Boolean, Boolean> forBoolean(@NonNull String r10, int r11) {
            return new Field(6, false, 6, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static <T extends FastJsonResponse> Field<T, T> forConcreteType(@NonNull String r10, int r11, @NonNull Class<T> r12) {
            return new Field(11, false, 11, false, r10, r11, r12, null);
        }

        @NonNull
        @KeepForSdk
        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(@NonNull String r10, int r11, @NonNull Class<T> r12) {
            return new Field(11, true, 11, true, r10, r11, r12, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Double, Double> forDouble(@NonNull String r10, int r11) {
            return new Field(4, false, 4, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Float, Float> forFloat(@NonNull String r10, int r11) {
            return new Field(3, false, 3, false, r10, r11, null, null);
        }

        @NonNull
        @VisibleForTesting
        @KeepForSdk
        public static Field<Integer, Integer> forInteger(@NonNull String r10, int r11) {
            return new Field(0, false, 0, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Long, Long> forLong(@NonNull String r10, int r11) {
            return new Field(2, false, 2, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<String, String> forString(@NonNull String r10, int r11) {
            return new Field(7, false, 7, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<HashMap<String, String>, HashMap<String, String>> forStringMap(@NonNull String r10, int r11) {
            return new Field(10, false, 10, false, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<ArrayList<String>, ArrayList<String>> forStrings(@NonNull String r10, int r11) {
            return new Field(7, true, 7, true, r10, r11, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field withConverter(@NonNull String r10, int r11, @NonNull FieldConverter<?, ?> r12, boolean r13) {
            r12.zaa();
            r12.zab();
            return new Field(7, r13, 0, false, r10, r11, null, r12);
        }

        static /* bridge */ /* synthetic */ FieldConverter zac(Field r0) {
            return r0.zak;
        }

        @KeepForSdk
        public int getSafeParcelableFieldId() {
            return this.zaf;
        }

        @NonNull
        public final String toString() {
            Objects.ToStringHelper r0 = Objects.toStringHelper(this).add("versionCode", Integer.valueOf(this.zai)).add("typeIn", Integer.valueOf(this.zaa)).add("typeInArray", Boolean.valueOf(this.zab)).add("typeOut", Integer.valueOf(this.zac)).add("typeOutArray", Boolean.valueOf(this.zad)).add("outputFieldName", this.zae).add("safeParcelFieldId", Integer.valueOf(this.zaf)).add("concreteTypeName", zag());
            Class r1 = this.zag;
            if (r1 == null) goto L5;
            r0.add("concreteType.class", r1.getCanonicalName());
        L5:
            FieldConverter r2 = this.zak;
            if (r2 == null) goto L9;
            r0.add("converterName", r2.getClass().getCanonicalName());
        L9:
            return r0.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel r5, int r6) {
            int r0 = SafeParcelWriter.beginObjectHeader(r5);
            SafeParcelWriter.writeInt(r5, 1, this.zai);
            SafeParcelWriter.writeInt(r5, 2, this.zaa);
            SafeParcelWriter.writeBoolean(r5, 3, this.zab);
            SafeParcelWriter.writeInt(r5, 4, this.zac);
            SafeParcelWriter.writeBoolean(r5, 5, this.zad);
            SafeParcelWriter.writeString(r5, 6, this.zae, false);
            SafeParcelWriter.writeInt(r5, 7, getSafeParcelableFieldId());
            SafeParcelWriter.writeString(r5, 8, zag(), false);
            SafeParcelWriter.writeParcelable(r5, 9, zaa(), r6, false);
            SafeParcelWriter.finishObjectHeader(r5, r0);
        }

        @Nullable
        final com.google.android.gms.common.server.converter.zaa zaa() {
            FieldConverter r0 = this.zak;
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.google.android.gms.common.server.converter.zaa.zaa(r0);
        }

        @NonNull
        public final Field zab() {
            return new Field(this.zai, this.zaa, this.zab, this.zac, this.zad, this.zae, this.zaf, this.zah, zaa());
        }

        @NonNull
        public final FastJsonResponse zad() throws InstantiationException, IllegalAccessException {
            Preconditions.checkNotNull(this.zag);
            Class r0 = this.zag;
            if (r0 != SafeParcelResponse.class) goto L7;
            Preconditions.checkNotNull(this.zah);
            Preconditions.checkNotNull(this.zaj, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.zaj, this.zah);
        L7:
            return (FastJsonResponse) r0.newInstance();
        }

        @NonNull
        public final Object zae(@Nullable Object r2) {
            Preconditions.checkNotNull(this.zak);
            return Preconditions.checkNotNull(this.zak.zac(r2));
        }

        @NonNull
        public final Object zaf(@NonNull Object r2) {
            Preconditions.checkNotNull(this.zak);
            return this.zak.zad(r2);
        }

        @Nullable
        final String zag() {
            String r0 = this.zah;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0;
        }

        @NonNull
        public final Map zah() {
            Preconditions.checkNotNull(this.zah);
            Preconditions.checkNotNull(this.zaj);
            return (Map) Preconditions.checkNotNull(this.zaj.zab(this.zah));
        }

        public final void zai(zan r1) {
            this.zaj = r1;
        }

        public final boolean zaj() {
            if (this.zak == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    @ShowFirstParty
    public interface FieldConverter<I, O> {
        int zaa();

        int zab();

        @Nullable
        Object zac(@NonNull Object r1);

        @NonNull
        Object zad(@NonNull Object r1);
    }

    public FastJsonResponse() {
    }

    @NonNull
    protected static final Object zaD(@NonNull Field r1, @Nullable Object r2) {
        if (Field.zac(r1) != null) goto L5;
        return r2;
    L5:
        return r1.zaf(r2);
    }

    private final void zaE(Field r4, @Nullable Object r5) {
        String r0 = r4.zae;
        Object r6 = r4.zae(r5);
        int r1 = r4.zac;
        switch(r1) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L25;
            case 3: goto L5;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L6;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        if (r6 == null) goto L9;
        setDecodedBytesInternal(r4, r0, (byte[]) r6);
        return;
    L9:
        zaG(r0);
        return;
    L11:
        setStringInternal(r4, r0, (String) r6);
        return;
    L13:
        if (r6 == null) goto L16;
        setBooleanInternal(r4, r0, ((Boolean) r6).booleanValue());
        return;
    L16:
        zaG(r0);
        return;
    L18:
        zab(r4, r0, (BigDecimal) r6);
        return;
    L20:
        if (r6 == null) goto L23;
        zan(r4, r0, ((Double) r6).doubleValue());
        return;
    L23:
        zaG(r0);
        return;
    L25:
        if (r6 == null) goto L28;
        setLongInternal(r4, r0, ((Long) r6).longValue());
        return;
    L28:
        zaG(r0);
        return;
    L30:
        zaf(r4, r0, (BigInteger) r6);
        return;
    L32:
        if (r6 == null) goto L35;
        setIntegerInternal(r4, r0, ((Integer) r6).intValue());
        return;
    L35:
        zaG(r0);
        return;
    L5:
        throw new IllegalStateException("Unsupported type for conversion: " + r1);
    }

    private static final void zaF(StringBuilder r2, Field r3, Object r4) {
        int r0 = r3.zaa;
        if (r0 != 11) goto L5;
        Class r5 = r3.zag;
        Preconditions.checkNotNull(r5);
        String r6 = ((FastJsonResponse) r5.cast(r4)).toString();
    L7:
        r2.append(r6);
        return;
    L5:
        if (r0 != 7) goto L9;
        r6 = "\"";
        r2.append("\"");
        r2.append(JsonUtils.escapeString((String) r4));
        goto L7
    L9:
        r2.append(r4);
    }

    private static final void zaG(String r3) {
        if (Log.isLoggable("FastJsonResponse", 6) == false) goto L6;
        Log.e("FastJsonResponse", "Output field (" + r3 + ") has a null value, but expected a primitive");
        return;
    }

    @KeepForSdk
    public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList<T> r3) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    @KeepForSdk
    public <T extends FastJsonResponse> void addConcreteTypeInternal(@NonNull Field r1, @NonNull String r2, @NonNull T r3) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @NonNull
    @KeepForSdk
    public abstract Map<String, Field<?, ?>> getFieldMappings();

    @Nullable
    @KeepForSdk
    protected Object getFieldValue(@NonNull Field r6) {
        String r0 = r6.zae;
        if (r6.zag == null) goto L15;
        if (getValueObject(r0) != null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "Concrete field shouldn't be value object: %s", new Object[]{r6.zae});
        return getClass().getMethod("get" + Character.toUpperCase(r0.charAt(0)) + r0.substring(1), new Class[0]).invoke(this, new Object[0]);
    L11:
        e = move-exception;
        throw new RuntimeException(e);
    L7:
        r1 = false;
        goto L8
    L15:
        return getValueObject(r0);
    }

    @Nullable
    @KeepForSdk
    protected abstract Object getValueObject(@NonNull String r1);

    @KeepForSdk
    protected boolean isFieldSet(@NonNull Field r3) {
        if (r3.zac != 11) goto L11;
        if (r3.zad == false) goto L9;
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    L9:
        throw new UnsupportedOperationException("Concrete types not supported");
    L11:
        return isPrimitiveFieldSet(r3.zae);
    }

    @KeepForSdk
    protected abstract boolean isPrimitiveFieldSet(@NonNull String r1);

    @KeepForSdk
    protected void setBooleanInternal(@NonNull Field<?, ?> r1, @NonNull String r2, boolean r3) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    @KeepForSdk
    protected void setDecodedBytesInternal(@NonNull Field<?, ?> r1, @NonNull String r2, @Nullable byte[] r3) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    @KeepForSdk
    protected void setIntegerInternal(@NonNull Field<?, ?> r1, @NonNull String r2, int r3) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    @KeepForSdk
    protected void setLongInternal(@NonNull Field<?, ?> r1, @NonNull String r2, long r3) {
        throw new UnsupportedOperationException("Long not supported");
    }

    @KeepForSdk
    protected void setStringInternal(@NonNull Field<?, ?> r1, @NonNull String r2, @Nullable String r3) {
        throw new UnsupportedOperationException("String not supported");
    }

    @KeepForSdk
    protected void setStringMapInternal(@NonNull Field<?, ?> r1, @NonNull String r2, @Nullable Map<String, String> r3) {
        throw new UnsupportedOperationException("String map not supported");
    }

    @KeepForSdk
    protected void setStringsInternal(@NonNull Field<?, ?> r1, @NonNull String r2, @Nullable ArrayList<String> r3) {
        throw new UnsupportedOperationException("String list not supported");
    }

    @NonNull
    @KeepForSdk
    public String toString() {
        Map<String, Field<?, ?>> r0 = getFieldMappings();
        StringBuilder r1 = new StringBuilder(100);
        Iterator<String> r2 = r0.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L34;
        String r3 = r2.next();
        Field<?, ?> r4 = r0.get(r3);
        if (isFieldSet(r4) == false) goto L4;
        Object r5 = zaD(r4, getFieldValue(r4));
        if (r1.length() != 0) goto L10;
        r1.append("{");
    L11:
        r1.append("\"");
        r1.append(r3);
        r1.append("\":");
        if (r5 == null) goto L13;
        switch(r4.zac) {
            case 8: goto L22;
            case 9: goto L21;
            case 10: goto L20;
            default: goto L18;
        };
    L20:
        MapUtils.writeStringMapToJson(r1, (HashMap) r5);
        goto L4
    L21:
        r1.append("\"");
        String r6 = Base64Utils.encodeUrlSafe((byte[]) r5);
    L23:
        r1.append(r6);
        r1.append("\"");
        goto L4
    L22:
        r1.append("\"");
        r6 = Base64Utils.encode((byte[]) r5);
        goto L23
    L18:
        if (r4.zab == true) goto L19;
        zaF(r1, r4, r5);
        goto L4
    L19:
        ArrayList r7 = (ArrayList) r5;
        r1.append("[");
        int r8 = r7.size();
        int r9 = 0;
    L24:
        if (r9 >= r8) goto L31;
        if (r9 <= 0) goto L27;
        r1.append(",");
    L27:
        Object r10 = r7.get(r9);
        if (r10 == null) goto L30;
        zaF(r1, r4, r10);
    L30:
        r9 = r9 + 1;
        goto L24
    L31:
        String r11 = "]";
    L14:
        r1.append(r11);
        goto L4
    L13:
        r11 = "null";
        goto L14
    L10:
        r1.append(",");
        goto L11
    L34:
        if (r1.length() <= 0) goto L36;
        String r12 = "}";
    L37:
        r1.append(r12);
        return r1.toString();
    L36:
        r12 = "{}";
        goto L37
    }

    public final void zaA(@NonNull Field r2, @Nullable String r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        setStringInternal(r2, r2.zae, r3);
    }

    public final void zaB(@NonNull Field r2, @Nullable Map r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        setStringMapInternal(r2, r2.zae, r3);
    }

    public final void zaC(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        setStringsInternal(r2, r2.zae, r3);
    }

    public final void zaa(@NonNull Field r2, @Nullable BigDecimal r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zab(r2, r2.zae, r3);
    }

    protected void zab(@NonNull Field r1, @NonNull String r2, @Nullable BigDecimal r3) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public final void zac(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zad(r2, r2.zae, r3);
    }

    protected void zad(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public final void zae(@NonNull Field r2, @Nullable BigInteger r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zaf(r2, r2.zae, r3);
    }

    protected void zaf(@NonNull Field r1, @NonNull String r2, @Nullable BigInteger r3) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public final void zag(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zah(r2, r2.zae, r3);
    }

    protected void zah(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public final void zai(@NonNull Field r2, boolean r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, Boolean.valueOf(r3));
        return;
    L6:
        setBooleanInternal(r2, r2.zae, r3);
    }

    public final void zaj(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zak(r2, r2.zae, r3);
    }

    protected void zak(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zal(@NonNull Field r2, @Nullable byte[] r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        setDecodedBytesInternal(r2, r2.zae, r3);
    }

    public final void zam(@NonNull Field r2, double r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, Double.valueOf(r3));
        return;
    L6:
        zan(r2, r2.zae, r3);
    }

    protected void zan(@NonNull Field r1, @NonNull String r2, double r3) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public final void zao(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zap(r2, r2.zae, r3);
    }

    protected void zap(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public final void zaq(@NonNull Field r2, float r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, Float.valueOf(r3));
        return;
    L6:
        zar(r2, r2.zae, r3);
    }

    protected void zar(@NonNull Field r1, @NonNull String r2, float r3) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public final void zas(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zat(r2, r2.zae, r3);
    }

    protected void zat(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public final void zau(@NonNull Field r2, int r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, Integer.valueOf(r3));
        return;
    L6:
        setIntegerInternal(r2, r2.zae, r3);
    }

    public final void zav(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zaw(r2, r2.zae, r3);
    }

    protected void zaw(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public final void zax(@NonNull Field r2, long r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, Long.valueOf(r3));
        return;
    L6:
        setLongInternal(r2, r2.zae, r3);
    }

    public final void zay(@NonNull Field r2, @Nullable ArrayList r3) {
        if (Field.zac(r2) == null) goto L6;
        zaE(r2, r3);
        return;
    L6:
        zaz(r2, r2.zae, r3);
    }

    protected void zaz(@NonNull Field r1, @NonNull String r2, @Nullable ArrayList r3) {
        throw new UnsupportedOperationException("Long list not supported");
    }
}
