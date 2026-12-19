package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeAddParam extends AndroidMessage<ThemeAddParam, Builder> {
    public static final ProtoAdapter<ThemeAddParam> ADAPTER = null;
    public static final Parcelable.Creator<ThemeAddParam> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_EXPIRE = null;
    public static final String DEFAULT_SEQ_ID = "";
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<ThemeAddParam, Builder> {
        public String cid;
        public long expire;
        public String seq_id;
        public int theme_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeAddParam build() {
            return new ThemeAddParam(Integer.valueOf(this.theme_id), Long.valueOf(this.expire), Long.valueOf(this.uid), this.seq_id, this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder expire(Long r3) {
            this.expire = r3.longValue();
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeAddParam> r0 = ProtoAdapter.newMessageAdapter(ThemeAddParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_EXPIRE = 0L;
        DEFAULT_UID = 0L;
    }

    public ThemeAddParam(Integer r8, Long r9, Long r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ThemeAddParam(Integer r2, Long r3, Long r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.theme_id = r2;
        this.expire = r3;
        this.uid = r4;
        this.seq_id = r5;
        this.cid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeAddParam) == true) goto L8;
        return false;
    L8:
        ThemeAddParam r6 = (ThemeAddParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L21;
        if (Internal.equals(this.expire, r6.expire) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.seq_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.cid;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_id = this.theme_id.intValue();
        r0.expire = this.expire.longValue();
        r0.uid = this.uid.longValue();
        r0.seq_id = this.seq_id;
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
