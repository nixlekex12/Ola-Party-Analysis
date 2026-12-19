package net.ihago.uinfo.api.uinfo;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateUinfoReq extends AndroidMessage<UpdateUinfoReq, Builder> {
    public static final ProtoAdapter<UpdateUinfoReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateUinfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo selector;

    public static final class Builder extends Message.Builder<UpdateUinfoReq, Builder> {
        public UserInfo info;
        public UserInfo selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateUinfoReq build() {
            return new UpdateUinfoReq(this.info, this.selector, super.buildUnknownFields());
        }

        public Builder info(UserInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder selector(UserInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateUinfoReq> r0 = ProtoAdapter.newMessageAdapter(UpdateUinfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateUinfoReq(UserInfo r2, UserInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UpdateUinfoReq(UserInfo r2, UserInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.info = r2;
        this.selector = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateUinfoReq) == true) goto L8;
        return false;
    L8:
        UpdateUinfoReq r6 = (UpdateUinfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L15;
        if (Internal.equals(this.selector, r6.selector) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.selector;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.info = this.info;
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
