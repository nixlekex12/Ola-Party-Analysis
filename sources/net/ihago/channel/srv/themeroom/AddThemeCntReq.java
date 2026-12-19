package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddThemeCntReq extends AndroidMessage<AddThemeCntReq, Builder> {
    public static final ProtoAdapter<AddThemeCntReq> ADAPTER = null;
    public static final Parcelable.Creator<AddThemeCntReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_EXPIRE = null;
    public static final String DEFAULT_SEQ_ID = "";
    public static final Integer DEFAULT_THEME_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer theme_id;

    public static final class Builder extends Message.Builder<AddThemeCntReq, Builder> {
        public String cid;
        public long expire;
        public String seq_id;
        public int theme_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddThemeCntReq build() {
            return new AddThemeCntReq(Integer.valueOf(this.theme_id), Long.valueOf(this.expire), this.seq_id, this.cid, super.buildUnknownFields());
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
    }

    static {
        ProtoAdapter<AddThemeCntReq> r0 = ProtoAdapter.newMessageAdapter(AddThemeCntReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_EXPIRE = 0L;
    }

    public AddThemeCntReq(Integer r7, Long r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AddThemeCntReq(Integer r2, Long r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.theme_id = r2;
        this.expire = r3;
        this.seq_id = r4;
        this.cid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddThemeCntReq) == true) goto L8;
        return false;
    L8:
        AddThemeCntReq r6 = (AddThemeCntReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L19;
        if (Internal.equals(this.expire, r6.expire) == false) goto L19;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        String r9 = this.seq_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.seq_id = this.seq_id;
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
