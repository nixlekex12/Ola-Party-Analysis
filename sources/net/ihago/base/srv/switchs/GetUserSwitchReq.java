package net.ihago.base.srv.switchs;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserSwitchReq extends AndroidMessage<GetUserSwitchReq, Builder> {
    public static final ProtoAdapter<GetUserSwitchReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserSwitchReq> CREATOR = null;
    public static final Long DEFAULT_BIZ_ID = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> switchs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserSwitchReq, Builder> {
        public long biz_id;
        public List<String> switchs;
        public long uid;

        public Builder() {
            this.switchs = Internal.newMutableList();
        }

        public Builder biz_id(Long r3) {
            this.biz_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserSwitchReq build() {
            return new GetUserSwitchReq(Long.valueOf(this.uid), Long.valueOf(this.biz_id), this.switchs, super.buildUnknownFields());
        }

        public Builder switchs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.switchs = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserSwitchReq> r0 = ProtoAdapter.newMessageAdapter(GetUserSwitchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BIZ_ID = 0L;
    }

    public GetUserSwitchReq(Long r2, Long r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserSwitchReq(Long r2, Long r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.biz_id = r3;
        this.switchs = Internal.immutableCopyOf("switchs", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserSwitchReq) == true) goto L8;
        return false;
    L8:
        GetUserSwitchReq r6 = (GetUserSwitchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.biz_id, r6.biz_id) == false) goto L17;
        if (this.switchs.equals(r6.switchs) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.biz_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.switchs.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.biz_id = this.biz_id.longValue();
        r0.switchs = Internal.copyOf(this.switchs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
