package net.ihago.room.srv.navigationbar;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BossEditActivityReq extends AndroidMessage<BossEditActivityReq, Builder> {
    public static final ProtoAdapter<BossEditActivityReq> ADAPTER = null;
    public static final Parcelable.Creator<BossEditActivityReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.navigationbar.ActivityConfig#ADAPTER", tag = 1)
    public final ActivityConfig act_info;

    public static final class Builder extends Message.Builder<BossEditActivityReq, Builder> {
        public ActivityConfig act_info;

        public Builder() {
        }

        public Builder act_info(ActivityConfig r1) {
            this.act_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BossEditActivityReq build() {
            return new BossEditActivityReq(this.act_info, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<BossEditActivityReq> r0 = ProtoAdapter.newMessageAdapter(BossEditActivityReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BossEditActivityReq(ActivityConfig r2) {
        this(r2, ByteString.EMPTY);
    }

    public BossEditActivityReq(ActivityConfig r2, ByteString r3) {
        super(ADAPTER, r3);
        this.act_info = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BossEditActivityReq) == true) goto L8;
        return false;
    L8:
        BossEditActivityReq r6 = (BossEditActivityReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        ActivityConfig r2 = this.act_info;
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
        r0.act_info = this.act_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
