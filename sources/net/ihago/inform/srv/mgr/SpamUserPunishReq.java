package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpamUserPunishReq extends AndroidMessage<SpamUserPunishReq, Builder> {
    public static final ProtoAdapter<SpamUserPunishReq> ADAPTER = null;
    public static final Parcelable.Creator<SpamUserPunishReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_FORWARD = null;
    public static final String DEFAULT_SEQ = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_VCID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_forward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String vcid;

    public static final class Builder extends Message.Builder<SpamUserPunishReq, Builder> {
        public String cid;
        public boolean is_forward;
        public String seq;
        public int type;
        public long uid;
        public List<String> urls;
        public String vcid;

        public Builder() {
            this.urls = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpamUserPunishReq build() {
            return new SpamUserPunishReq(this.seq, Long.valueOf(this.uid), this.cid, this.vcid, this.urls, Boolean.valueOf(this.is_forward), Integer.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_forward(Boolean r1) {
            this.is_forward = r1.booleanValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder urls(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.urls = r1;
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpamUserPunishReq> r0 = ProtoAdapter.newMessageAdapter(SpamUserPunishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_IS_FORWARD = Boolean.FALSE;
        DEFAULT_TYPE = 0;
    }

    public SpamUserPunishReq(String r10, Long r11, String r12, String r13, List<String> r14, Boolean r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SpamUserPunishReq(String r2, Long r3, String r4, String r5, List<String> r6, Boolean r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.seq = r2;
        this.uid = r3;
        this.cid = r4;
        this.vcid = r5;
        this.urls = Internal.immutableCopyOf("urls", r6);
        this.is_forward = r7;
        this.type = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpamUserPunishReq) == true) goto L8;
        return false;
    L8:
        SpamUserPunishReq r6 = (SpamUserPunishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.seq, r6.seq) == false) goto L25;
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L25;
        if (this.urls.equals(r6.urls) == false) goto L25;
        if (Internal.equals(this.is_forward, r6.is_forward) == false) goto L25;
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.vcid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.urls.hashCode()) * 37;
        Boolean r15 = this.is_forward;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.type;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seq = this.seq;
        r0.uid = this.uid.longValue();
        r0.cid = this.cid;
        r0.vcid = this.vcid;
        r0.urls = Internal.copyOf(this.urls);
        r0.is_forward = this.is_forward.booleanValue();
        r0.type = this.type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
