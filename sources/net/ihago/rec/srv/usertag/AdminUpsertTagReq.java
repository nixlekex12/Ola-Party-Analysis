package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdminUpsertTagReq extends AndroidMessage<AdminUpsertTagReq, Builder> {
    public static final ProtoAdapter<AdminUpsertTagReq> ADAPTER = null;
    public static final Parcelable.Creator<AdminUpsertTagReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.usertag.AdminUserTagConf#ADAPTER", tag = 1)
    public final AdminUserTagConf admin_user_tag_conf;

    public static final class Builder extends Message.Builder<AdminUpsertTagReq, Builder> {
        public AdminUserTagConf admin_user_tag_conf;

        public Builder() {
        }

        public Builder admin_user_tag_conf(AdminUserTagConf r1) {
            this.admin_user_tag_conf = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdminUpsertTagReq build() {
            return new AdminUpsertTagReq(this.admin_user_tag_conf, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<AdminUpsertTagReq> r0 = ProtoAdapter.newMessageAdapter(AdminUpsertTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AdminUpsertTagReq(AdminUserTagConf r2) {
        this(r2, ByteString.EMPTY);
    }

    public AdminUpsertTagReq(AdminUserTagConf r2, ByteString r3) {
        super(ADAPTER, r3);
        this.admin_user_tag_conf = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdminUpsertTagReq) == true) goto L8;
        return false;
    L8:
        AdminUpsertTagReq r6 = (AdminUpsertTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.admin_user_tag_conf, r6.admin_user_tag_conf) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        AdminUserTagConf r2 = this.admin_user_tag_conf;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.admin_user_tag_conf = this.admin_user_tag_conf;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
