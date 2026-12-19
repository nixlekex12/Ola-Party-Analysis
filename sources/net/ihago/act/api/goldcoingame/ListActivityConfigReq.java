package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ListActivityConfigReq extends AndroidMessage<ListActivityConfigReq, Builder> {
    public static final ProtoAdapter<ListActivityConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<ListActivityConfigReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ActivityConfig#ADAPTER", tag = 3)
    public final ActivityConfig activity;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    public static final class Builder extends Message.Builder<ListActivityConfigReq, Builder> {
        public ActivityConfig activity;
        public BaseReq base;
        public Page page;

        public Builder() {
        }

        public Builder activity(ActivityConfig r1) {
            this.activity = r1;
            return this;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListActivityConfigReq build() {
            return new ListActivityConfigReq(this.base, this.page, this.activity, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListActivityConfigReq> r0 = ProtoAdapter.newMessageAdapter(ListActivityConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListActivityConfigReq(BaseReq r2, Page r3, ActivityConfig r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListActivityConfigReq(BaseReq r2, Page r3, ActivityConfig r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.page = r3;
        this.activity = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListActivityConfigReq) == true) goto L8;
        return false;
    L8:
        ListActivityConfigReq r6 = (ListActivityConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (Internal.equals(this.activity, r6.activity) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ActivityConfig r9 = this.activity;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.page = this.page;
        r0.activity = this.activity;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
