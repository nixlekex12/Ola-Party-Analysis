package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.ArrayUtils;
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
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
@KeepForSdk
@SafeParcelable.Class(creator = "SafeParcelResponseCreator")
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = null;

    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zaa;

    @SafeParcelable.Field(getter = "getParcel", id = 2)
    private final Parcel zab;
    private final int zac;

    @SafeParcelable.Field(getter = "getFieldMappingDictionary", id = 3)
    private final zan zad;

    @Nullable
    private final String zae;
    private int zaf;
    private int zag;

    static {
        CREATOR = new zaq();
    }

    @SafeParcelable.Constructor
    SafeParcelResponse(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) Parcel r2, @SafeParcelable.Param(id = 3) zan r3) {
        this.zaa = r1;
        this.zab = (Parcel) Preconditions.checkNotNull(r2);
        this.zac = 2;
        this.zad = r3;
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        this.zae = r4;
        this.zaf = 2;
        return;
    L5:
        r4 = r3.zaa();
        goto L6
    }

    private SafeParcelResponse(SafeParcelable r4, zan r5, String r6) {
        this.zaa = 1;
        Parcel r1 = Parcel.obtain();
        this.zab = r1;
        r4.writeToParcel(r1, 0);
        this.zac = 1;
        this.zad = (zan) Preconditions.checkNotNull(r5);
        this.zae = (String) Preconditions.checkNotNull(r6);
        this.zaf = 2;
    }

    public SafeParcelResponse(zan r2, String r3) {
        this.zaa = 1;
        this.zab = Parcel.obtain();
        this.zac = 0;
        this.zad = (zan) Preconditions.checkNotNull(r2);
        this.zae = (String) Preconditions.checkNotNull(r3);
        this.zaf = 0;
    }

    @NonNull
    @KeepForSdk
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(@NonNull T r3) {
        String r0 = (String) Preconditions.checkNotNull(r3.getClass().getCanonicalName());
        zan r1 = new zan(r3.getClass());
        zaF(r1, r3);
        r1.zac();
        r1.zad();
        return new SafeParcelResponse(r3, r1, r0);
    }

    private static void zaF(zan r3, FastJsonResponse r4) {
        Class<?> r0 = r4.getClass();
        if (r3.zaf(r0) == true) goto L17;
        Map<String, FastJsonResponse.Field<?, ?>> r5 = r4.getFieldMappings();
        r3.zae(r0, r5);
        Iterator<String> r1 = r5.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L24;
        FastJsonResponse.Field<?, ?> r2 = r5.get(r1.next());
        Class r6 = r2.zag;
        if (r6 == null) goto L6;
        zaF(r3, (FastJsonResponse) r6.newInstance());     // Catch: IllegalAccessException -> L11 InstantiationException -> L14
    L11:
        e = move-exception;
        throw new IllegalStateException("Could not access object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(r2.zag)).getCanonicalName())), e);
    L14:
        e = move-exception;
        throw new IllegalStateException("Could not instantiate an object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(r2.zag)).getCanonicalName())), e);
    L24:
        return;
    }

    private final void zaG(FastJsonResponse.Field r3) {
        if (r3.zaf == (-1)) goto L17;
        Parcel r4 = this.zab;
        if (r4 == null) goto L15;
        int r0 = this.zaf;
        if (r0 == 0) goto L12;
        if (r0 != 1) goto L11;
        return;
    L11:
        throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
    L12:
        this.zag = SafeParcelWriter.beginObjectHeader(r4);
        this.zaf = 1;
        return;
    L15:
        throw new IllegalStateException("Internal Parcel object is null.");
    L17:
        throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
    }

    private final void zaH(StringBuilder r11, Map r12, Parcel r13) {
        SparseArray r0 = new SparseArray();
        Iterator r14 = r12.entrySet().iterator();
    L4:
        if (r14.hasNext() == false) goto L6;
        Map.Entry r1 = (Map.Entry) r14.next();
        r0.put(((FastJsonResponse.Field) r1.getValue()).getSafeParcelableFieldId(), r1);
        goto L4
    L6:
        r11.append('{');
        int r15 = SafeParcelReader.validateObjectHeader(r13);
        boolean r3 = false;
    L8:
        if (r13.dataPosition() >= r15) goto L88;
        int r4 = SafeParcelReader.readHeader(r13);
        Map.Entry r5 = (Map.Entry) r0.get(SafeParcelReader.getFieldId(r4));
        if (r5 == null) goto L8;
        if (r3 == false) goto L14;
        r11.append(",");
    L14:
        String r6 = (String) r5.getKey();
        FastJsonResponse.Field r7 = (FastJsonResponse.Field) r5.getValue();
        r11.append("\"");
        r11.append(r6);
        r11.append("\":");
        if (r7.zaj() == false) goto L40;
        int r8 = r7.zac;
        switch(r8) {
            case 0: goto L35;
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L31;
            case 5: goto L30;
            case 6: goto L29;
            case 7: goto L28;
            case 8: goto L27;
            case 9: goto L27;
            case 10: goto L22;
            case 11: goto L21;
            default: goto L19;
        };
    L22:
        Bundle r9 = SafeParcelReader.createBundle(r13, r4);
        HashMap r10 = new HashMap();
        Iterator<String> r16 = r9.keySet().iterator();
    L24:
        if (r16.hasNext() == false) goto L26;
        String r17 = r16.next();
        r10.put(r17, (String) Preconditions.checkNotNull(r9.getString(r17)));
        goto L24
    L26:
        Object r18 = FastJsonResponse.zaD(r7, r10);
    L37:
        zaJ(r11, r7, r18);
    L38:
        r3 = true;
        goto L8
    L27:
        r18 = FastJsonResponse.zaD(r7, SafeParcelReader.createByteArray(r13, r4));
        goto L37
    L28:
        Object r19 = SafeParcelReader.createString(r13, r4);
    L36:
        r18 = FastJsonResponse.zaD(r7, r19);
        goto L37
    L29:
        r19 = Boolean.valueOf(SafeParcelReader.readBoolean(r13, r4));
        goto L36
    L30:
        r19 = SafeParcelReader.createBigDecimal(r13, r4);
        goto L36
    L31:
        r19 = Double.valueOf(SafeParcelReader.readDouble(r13, r4));
        goto L36
    L32:
        r19 = Float.valueOf(SafeParcelReader.readFloat(r13, r4));
        goto L36
    L33:
        r19 = Long.valueOf(SafeParcelReader.readLong(r13, r4));
        goto L36
    L34:
        r19 = SafeParcelReader.createBigInteger(r13, r4);
        goto L36
    L35:
        r19 = Integer.valueOf(SafeParcelReader.readInt(r13, r4));
        goto L36
    L19:
        throw new IllegalArgumentException("Unknown field out type = " + r8);
    L21:
        throw new IllegalArgumentException("Method does not accept concrete type.");
    L40:
        if (r7.zad == false) goto L63;
        r11.append("[");
        switch(r7.zac) {
            case 0: goto L59;
            case 1: goto L58;
            case 2: goto L57;
            case 3: goto L56;
            case 4: goto L55;
            case 5: goto L54;
            case 6: goto L53;
            case 7: goto L52;
            case 8: goto L51;
            case 9: goto L51;
            case 10: goto L51;
            case 11: goto L45;
            default: goto L44;
        };
    L45:
        Parcel[] r20 = SafeParcelReader.createParcelArray(r13, r4);
        int r21 = r20.length;
        int r22 = 0;
    L46:
        if (r22 >= r21) goto L60;
        if (r22 <= 0) goto L49;
        r11.append(",");
    L49:
        r20[r22].setDataPosition(0);
        zaH(r11, r7.zah(), r20[r22]);
        r22 = r22 + 1;
    L60:
        String r23 = "]";
    L61:
        r11.append(r23);
        goto L38
    L52:
        ArrayUtils.writeStringArray(r11, SafeParcelReader.createStringArray(r13, r4));
        goto L60
    L53:
        ArrayUtils.writeArray(r11, SafeParcelReader.createBooleanArray(r13, r4));
        goto L60
    L54:
        ArrayUtils.writeArray(r11, SafeParcelReader.createBigDecimalArray(r13, r4));
        goto L60
    L55:
        ArrayUtils.writeArray(r11, SafeParcelReader.createDoubleArray(r13, r4));
        goto L60
    L56:
        ArrayUtils.writeArray(r11, SafeParcelReader.createFloatArray(r13, r4));
        goto L60
    L57:
        ArrayUtils.writeArray(r11, SafeParcelReader.createLongArray(r13, r4));
        goto L60
    L58:
        ArrayUtils.writeArray(r11, SafeParcelReader.createBigIntegerArray(r13, r4));
        goto L60
    L59:
        ArrayUtils.writeArray(r11, SafeParcelReader.createIntArray(r13, r4));
        goto L60
    L44:
        throw new IllegalStateException("Unknown field type out.");
    L51:
        throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
    L63:
        switch(r7.zac) {
            case 0: goto L86;
            case 1: goto L84;
            case 2: goto L83;
            case 3: goto L82;
            case 4: goto L81;
            case 5: goto L80;
            case 6: goto L79;
            case 7: goto L77;
            case 8: goto L76;
            case 9: goto L75;
            case 10: goto L67;
            case 11: goto L66;
            default: goto L65;
        };
    L66:
        Parcel r24 = SafeParcelReader.createParcel(r13, r4);
        r24.setDataPosition(0);
        zaH(r11, r7.zah(), r24);
        goto L38
    L67:
        Bundle r25 = SafeParcelReader.createBundle(r13, r4);
        Set<String> r26 = r25.keySet();
        r11.append("{");
        Iterator<String> r27 = r26.iterator();
        boolean r28 = true;
    L69:
        if (r27.hasNext() == false) goto L74;
        String r29 = r27.next();
        if (r28 == true) goto L73;
        r11.append(",");
    L73:
        r11.append("\"");
        r11.append(r29);
        r11.append("\":\"");
        r11.append(JsonUtils.escapeString(r25.getString(r29)));
        r11.append("\"");
        r28 = false;
        goto L69
    L74:
        r23 = "}";
        goto L61
    L75:
        byte[] r30 = SafeParcelReader.createByteArray(r13, r4);
        r11.append("\"");
        String r31 = Base64Utils.encodeUrlSafe(r30);
    L78:
        r11.append(r31);
        r11.append("\"");
        goto L38
    L76:
        byte[] r32 = SafeParcelReader.createByteArray(r13, r4);
        r11.append("\"");
        r31 = Base64Utils.encode(r32);
        goto L78
    L77:
        String r33 = SafeParcelReader.createString(r13, r4);
        r11.append("\"");
        r31 = JsonUtils.escapeString(r33);
        goto L78
    L79:
        r11.append(SafeParcelReader.readBoolean(r13, r4));
        goto L38
    L80:
        Object r34 = SafeParcelReader.createBigDecimal(r13, r4);
    L85:
        r11.append(r34);
        goto L38
    L81:
        r11.append(SafeParcelReader.readDouble(r13, r4));
        goto L38
    L82:
        r11.append(SafeParcelReader.readFloat(r13, r4));
        goto L38
    L83:
        r11.append(SafeParcelReader.readLong(r13, r4));
        goto L38
    L84:
        r34 = SafeParcelReader.createBigInteger(r13, r4);
        goto L85
    L86:
        r11.append(SafeParcelReader.readInt(r13, r4));
        goto L38
    L65:
        throw new IllegalStateException("Unknown field type out");
    L88:
        if (r13.dataPosition() != r15) goto L92;
        r11.append('}');
        return;
    L92:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r15, r13);
    }

    private static final void zaI(StringBuilder r1, int r2, @Nullable Object r3) {
        switch(r2) {
            case 0: goto L16;
            case 1: goto L16;
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L7;
            default: goto L5;
        };
    L8:
        MapUtils.writeStringMapToJson(r1, (HashMap) Preconditions.checkNotNull(r3));
        return;
    L10:
        r1.append("\"");
        r1.append(Base64Utils.encodeUrlSafe((byte[]) r3));
        r1.append("\"");
        return;
    L12:
        r1.append("\"");
        r1.append(Base64Utils.encode((byte[]) r3));
        r1.append("\"");
        return;
    L14:
        r1.append("\"");
        r1.append(JsonUtils.escapeString(Preconditions.checkNotNull(r3).toString()));
        r1.append("\"");
        return;
    L16:
        r1.append(r3);
        return;
    L5:
        throw new IllegalArgumentException("Unknown type = " + r2);
    L7:
        throw new IllegalArgumentException("Method does not accept concrete type.");
    }

    private static final void zaJ(StringBuilder r4, FastJsonResponse.Field r5, Object r6) {
        if (r5.zab == false) goto L11;
        ArrayList r7 = (ArrayList) r6;
        r4.append("[");
        int r0 = r7.size();
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L9;
        if (r1 == 0) goto L8;
        r4.append(",");
    L8:
        zaI(r4, r5.zaa, r7.get(r1));
        r1 = r1 + 1;
        goto L5
    L9:
        r4.append("]");
        return;
    L11:
        zaI(r4, r5.zaa, r6);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final <T extends FastJsonResponse> void addConcreteTypeArrayInternal(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList<T> r6) {
        zaG(r4);
        ArrayList r7 = new ArrayList();
        ((ArrayList) Preconditions.checkNotNull(r6)).size();
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r7.add(((SafeParcelResponse) r6.get(r1)).zaE());
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeParcelList(this.zab, r4.getSafeParcelableFieldId(), r7, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final <T extends FastJsonResponse> void addConcreteTypeInternal(@NonNull FastJsonResponse.Field r2, @NonNull String r3, @NonNull T r4) {
        zaG(r2);
        Parcel r5 = ((SafeParcelResponse) r4).zaE();
        SafeParcelWriter.writeParcel(this.zab, r2.getSafeParcelableFieldId(), r5, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public final Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        zan r0 = this.zad;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.zab((String) Preconditions.checkNotNull(this.zae));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final Object getValueObject(@NonNull String r2) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isPrimitiveFieldSet(@NonNull String r2) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setBooleanInternal(@NonNull FastJsonResponse.Field<?, ?> r1, @NonNull String r2, boolean r3) {
        zaG(r1);
        SafeParcelWriter.writeBoolean(this.zab, r1.getSafeParcelableFieldId(), r3);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setDecodedBytesInternal(@NonNull FastJsonResponse.Field<?, ?> r2, @NonNull String r3, @Nullable byte[] r4) {
        zaG(r2);
        SafeParcelWriter.writeByteArray(this.zab, r2.getSafeParcelableFieldId(), r4, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> r1, @NonNull String r2, int r3) {
        zaG(r1);
        SafeParcelWriter.writeInt(this.zab, r1.getSafeParcelableFieldId(), r3);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setLongInternal(@NonNull FastJsonResponse.Field<?, ?> r1, @NonNull String r2, long r3) {
        zaG(r1);
        SafeParcelWriter.writeLong(this.zab, r1.getSafeParcelableFieldId(), r3);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> r2, @NonNull String r3, @Nullable String r4) {
        zaG(r2);
        SafeParcelWriter.writeString(this.zab, r2.getSafeParcelableFieldId(), r4, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringMapInternal(@NonNull FastJsonResponse.Field<?, ?> r4, @NonNull String r5, @Nullable Map<String, String> r6) {
        zaG(r4);
        Bundle r7 = new Bundle();
        Iterator r0 = ((Map) Preconditions.checkNotNull(r6)).keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        String r1 = (String) r0.next();
        r7.putString(r1, r6.get(r1));
        goto L4
    L6:
        SafeParcelWriter.writeBundle(this.zab, r4.getSafeParcelableFieldId(), r7, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringsInternal(@NonNull FastJsonResponse.Field<?, ?> r4, @NonNull String r5, @Nullable ArrayList<String> r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        String[] r0 = new String[r7];
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L5;
        r0[r1] = r6.get(r1);
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeStringArray(this.zab, r4.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final String toString() {
        Preconditions.checkNotNull(this.zad, "Cannot convert to JSON on client side.");
        Parcel r0 = zaE();
        r0.setDataPosition(0);
        StringBuilder r1 = new StringBuilder(100);
        zaH(r1, (Map) Preconditions.checkNotNull(this.zad.zab((String) Preconditions.checkNotNull(this.zae))), r0);
        return r1.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r6, int r7) {
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, this.zaa);
        SafeParcelWriter.writeParcel(r6, 2, zaE(), false);
        if (this.zac == 0) goto L5;
        zan r1 = this.zad;
    L6:
        SafeParcelWriter.writeParcelable(r6, 3, r1, r7, false);
        SafeParcelWriter.finishObjectHeader(r6, r0);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @NonNull
    public final Parcel zaE() {
        int r0 = this.zaf;
        if (r0 != 0) goto L5;
        int r1 = SafeParcelWriter.beginObjectHeader(this.zab);
        this.zag = r1;
        SafeParcelWriter.finishObjectHeader(this.zab, r1);
    L9:
        this.zaf = 2;
    L11:
        return this.zab;
    L5:
        if (r0 != 1) goto L11;
        SafeParcelWriter.finishObjectHeader(this.zab, this.zag);
        goto L9
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zab(@NonNull FastJsonResponse.Field r2, @NonNull String r3, @Nullable BigDecimal r4) {
        zaG(r2);
        SafeParcelWriter.writeBigDecimal(this.zab, r2.getSafeParcelableFieldId(), r4, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zad(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        BigDecimal[] r0 = new BigDecimal[r7];
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L5;
        r0[r1] = (BigDecimal) r6.get(r1);
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeBigDecimalArray(this.zab, r4.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaf(@NonNull FastJsonResponse.Field r2, @NonNull String r3, @Nullable BigInteger r4) {
        zaG(r2);
        SafeParcelWriter.writeBigInteger(this.zab, r2.getSafeParcelableFieldId(), r4, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zah(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        BigInteger[] r0 = new BigInteger[r7];
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L5;
        r0[r1] = (BigInteger) r6.get(r1);
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeBigIntegerArray(this.zab, r4.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zak(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        boolean[] r0 = new boolean[r7];
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L5;
        r0[r1] = ((Boolean) r6.get(r1)).booleanValue();
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeBooleanArray(this.zab, r4.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zan(@NonNull FastJsonResponse.Field r1, @NonNull String r2, double r3) {
        zaG(r1);
        SafeParcelWriter.writeDouble(this.zab, r1.getSafeParcelableFieldId(), r3);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zap(@NonNull FastJsonResponse.Field r5, @NonNull String r6, @Nullable ArrayList r7) {
        zaG(r5);
        int r8 = ((ArrayList) Preconditions.checkNotNull(r7)).size();
        double[] r0 = new double[r8];
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L5;
        r0[r1] = ((Double) r7.get(r1)).doubleValue();
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeDoubleArray(this.zab, r5.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zar(@NonNull FastJsonResponse.Field r1, @NonNull String r2, float r3) {
        zaG(r1);
        SafeParcelWriter.writeFloat(this.zab, r1.getSafeParcelableFieldId(), r3);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zat(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        float[] r0 = new float[r7];
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L5;
        r0[r1] = ((Float) r6.get(r1)).floatValue();
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeFloatArray(this.zab, r4.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaw(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        int[] r0 = new int[r7];
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L5;
        r0[r1] = ((Integer) r6.get(r1)).intValue();
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeIntArray(this.zab, r4.getSafeParcelableFieldId(), r0, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaz(@NonNull FastJsonResponse.Field r5, @NonNull String r6, @Nullable ArrayList r7) {
        zaG(r5);
        int r8 = ((ArrayList) Preconditions.checkNotNull(r7)).size();
        long[] r0 = new long[r8];
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L5;
        r0[r1] = ((Long) r7.get(r1)).longValue();
        r1 = r1 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeLongArray(this.zab, r5.getSafeParcelableFieldId(), r0, true);
    }
}
