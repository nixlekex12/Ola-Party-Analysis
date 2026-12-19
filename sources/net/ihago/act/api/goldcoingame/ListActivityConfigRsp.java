package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ListActivityConfigRsp extends AndroidMessage<ListActivityConfigRsp, Builder> {
    public static final ProtoAdapter<ListActivityConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<ListActivityConfigRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ActivityConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ActivityConfig> activity;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    public static final class Builder extends Message.Builder<ListActivityConfigRsp, Builder> {
        public List<ActivityConfig> activity;
        public BaseRsp base;
        public Page page;

        public Builder() {
            this.activity = Internal.newMutableList();
        }

        public Builder activity(List<ActivityConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.activity = r1;
            return this;
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListActivityConfigRsp build() {
            return new ListActivityConfigRsp(this.base, this.activity, this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListActivityConfigRsp> r0 = ProtoAdapter.newMessageAdapter(ListActivityConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListActivityConfigRsp(BaseRsp r2, List<ActivityConfig> r3, Page r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListActivityConfigRsp(BaseRsp r2, List<ActivityConfig> r3, Page r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.activity = Internal.immutableCopyOf("activity", r3);
        this.page = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListActivityConfigRsp) == true) goto L8;
        return false;
    L8:
        ListActivityConfigRsp r6 = (ListActivityConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (this.activity.equals(r6.activity) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.activity.hashCode()) * 37;
        Page r6 = this.page;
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
        r0.base = this.base;
        r0.activity = Internal.copyOf(this.activity);
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
