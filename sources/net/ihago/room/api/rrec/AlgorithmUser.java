package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AlgorithmUser extends AndroidMessage<AlgorithmUser, Builder> {
    public static final ProtoAdapter<AlgorithmUser> ADAPTER = null;
    public static final Parcelable.Creator<AlgorithmUser> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_HDID = "";
    public static final String DEFAULT_LAN = "";
    public static final String DEFAULT_OS = "";
    public static final String DEFAULT_REGION = "";
    public static final Integer DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 7)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String hdid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String lan;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String os;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 6)
    public final Integer sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<AlgorithmUser, Builder> {
        public int age;
        public String hdid;
        public String lan;
        public String os;
        public String region;
        public int sex;
        public long uid;

        public Builder() {
        }

        public Builder age(Integer r1) {
            this.age = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AlgorithmUser build() {
            return new AlgorithmUser(Long.valueOf(this.uid), this.hdid, this.os, this.lan, this.region, Integer.valueOf(this.sex), Integer.valueOf(this.age), super.buildUnknownFields());
        }

        public Builder hdid(String r1) {
            this.hdid = r1;
            return this;
        }

        public Builder lan(String r1) {
            this.lan = r1;
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AlgorithmUser> r0 = ProtoAdapter.newMessageAdapter(AlgorithmUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0;
        DEFAULT_AGE = 0;
    }

    public AlgorithmUser(Long r10, String r11, String r12, String r13, String r14, Integer r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public AlgorithmUser(Long r2, String r3, String r4, String r5, String r6, Integer r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.hdid = r3;
        this.os = r4;
        this.lan = r5;
        this.region = r6;
        this.sex = r7;
        this.age = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AlgorithmUser) == true) goto L8;
        return false;
    L8:
        AlgorithmUser r6 = (AlgorithmUser) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.hdid, r6.hdid) == false) goto L25;
        if (Internal.equals(this.os, r6.os) == false) goto L25;
        if (Internal.equals(this.lan, r6.lan) == false) goto L25;
        if (Internal.equals(this.region, r6.region) == false) goto L25;
        if (Internal.equals(this.sex, r6.sex) == false) goto L25;
        if (Internal.equals(this.age, r6.age) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.hdid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.os;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.lan;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.region;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.sex;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.age;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.hdid = this.hdid;
        r0.os = this.os;
        r0.lan = this.lan;
        r0.region = this.region;
        r0.sex = this.sex.intValue();
        r0.age = this.age.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
