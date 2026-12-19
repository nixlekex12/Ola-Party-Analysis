package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CpInvite extends AndroidMessage<CpInvite, Builder> {
    public static final ProtoAdapter<CpInvite> ADAPTER = null;
    public static final Parcelable.Creator<CpInvite> CREATOR = null;
    public static final Long DEFAULT_DDL = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_PROP_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ddl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long prop_id;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo receiver;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo sender;

    public static final class Builder extends Message.Builder<CpInvite, Builder> {
        public long ddl;
        public String jump_url;
        public long prop_id;
        public UserInfo receiver;
        public UserInfo sender;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CpInvite build() {
            return new CpInvite(this.sender, this.receiver, Long.valueOf(this.prop_id), Long.valueOf(this.ddl), this.jump_url, super.buildUnknownFields());
        }

        public Builder ddl(Long r3) {
            this.ddl = r3.longValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder receiver(UserInfo r1) {
            this.receiver = r1;
            return this;
        }

        public Builder sender(UserInfo r1) {
            this.sender = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CpInvite> r0 = ProtoAdapter.newMessageAdapter(CpInvite.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROP_ID = 0L;
        DEFAULT_DDL = 0L;
    }

    public CpInvite(UserInfo r8, UserInfo r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CpInvite(UserInfo r2, UserInfo r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.sender = r2;
        this.receiver = r3;
        this.prop_id = r4;
        this.ddl = r5;
        this.jump_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpInvite) == true) goto L8;
        return false;
    L8:
        CpInvite r6 = (CpInvite) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.sender, r6.sender) == false) goto L21;
        if (Internal.equals(this.receiver, r6.receiver) == false) goto L21;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L21;
        if (Internal.equals(this.ddl, r6.ddl) == false) goto L21;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.sender;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.receiver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.prop_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ddl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump_url;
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
        r0.sender = this.sender;
        r0.receiver = this.receiver;
        r0.prop_id = this.prop_id.longValue();
        r0.ddl = this.ddl.longValue();
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
