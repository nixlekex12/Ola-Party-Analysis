package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HiidoInfo extends AndroidMessage<HiidoInfo, Builder> {
    public static final ProtoAdapter<HiidoInfo> ADAPTER = null;
    public static final Parcelable.Creator<HiidoInfo> CREATOR = null;
    public static final String DEFAULT_ACT_EXT = "";
    public static final String DEFAULT_ACT_ID = "";
    public static final String DEFAULT_ALG = "";
    public static final String DEFAULT_DL_SOURCE = "";
    public static final String DEFAULT_E_A = "";
    public static final String DEFAULT_E_B = "";
    public static final String DEFAULT_E_C = "";
    public static final String DEFAULT_PUSH_ID = "";
    public static final String DEFAULT_SID = "";
    public static final String DEFAULT_SRC_TYPE = "";
    public static final String DEFAULT_TAB_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String act_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String alg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String dl_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String e_a;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String e_b;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String e_c;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String push_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String src_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String tab_id;

    public static final class Builder extends Message.Builder<HiidoInfo, Builder> {
        public String act_ext;
        public String act_id;
        public String alg;
        public String dl_source;
        public String e_a;
        public String e_b;
        public String e_c;
        public String push_id;
        public String sid;
        public String src_type;
        public String tab_id;

        public Builder() {
        }

        public Builder act_ext(String r1) {
            this.act_ext = r1;
            return this;
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        public Builder alg(String r1) {
            this.alg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HiidoInfo build() {
            return new HiidoInfo(this.alg, this.sid, this.tab_id, this.dl_source, this.act_id, this.act_ext, this.src_type, this.e_a, this.e_b, this.e_c, this.push_id, super.buildUnknownFields());
        }

        public Builder dl_source(String r1) {
            this.dl_source = r1;
            return this;
        }

        public Builder e_a(String r1) {
            this.e_a = r1;
            return this;
        }

        public Builder e_b(String r1) {
            this.e_b = r1;
            return this;
        }

        public Builder e_c(String r1) {
            this.e_c = r1;
            return this;
        }

        public Builder push_id(String r1) {
            this.push_id = r1;
            return this;
        }

        public Builder sid(String r1) {
            this.sid = r1;
            return this;
        }

        public Builder src_type(String r1) {
            this.src_type = r1;
            return this;
        }

        public Builder tab_id(String r1) {
            this.tab_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HiidoInfo> r0 = ProtoAdapter.newMessageAdapter(HiidoInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public HiidoInfo(String r14, String r15, String r16, String r17, String r18, String r19, String r20, String r21, String r22, String r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public HiidoInfo(String r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.alg = r2;
        this.sid = r3;
        this.tab_id = r4;
        this.dl_source = r5;
        this.act_id = r6;
        this.act_ext = r7;
        this.src_type = r8;
        this.e_a = r9;
        this.e_b = r10;
        this.e_c = r11;
        this.push_id = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HiidoInfo) == true) goto L8;
        return false;
    L8:
        HiidoInfo r6 = (HiidoInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.alg, r6.alg) == false) goto L33;
        if (Internal.equals(this.sid, r6.sid) == false) goto L33;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L33;
        if (Internal.equals(this.dl_source, r6.dl_source) == false) goto L33;
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L33;
        if (Internal.equals(this.act_ext, r6.act_ext) == false) goto L33;
        if (Internal.equals(this.src_type, r6.src_type) == false) goto L33;
        if (Internal.equals(this.e_a, r6.e_a) == false) goto L33;
        if (Internal.equals(this.e_b, r6.e_b) == false) goto L33;
        if (Internal.equals(this.e_c, r6.e_c) == false) goto L33;
        if (Internal.equals(this.push_id, r6.push_id) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.alg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tab_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.dl_source;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.act_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.act_ext;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.src_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.e_a;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.e_b;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.e_c;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.push_id;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.alg = this.alg;
        r0.sid = this.sid;
        r0.tab_id = this.tab_id;
        r0.dl_source = this.dl_source;
        r0.act_id = this.act_id;
        r0.act_ext = this.act_ext;
        r0.src_type = this.src_type;
        r0.e_a = this.e_a;
        r0.e_b = this.e_b;
        r0.e_c = this.e_c;
        r0.push_id = this.push_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
