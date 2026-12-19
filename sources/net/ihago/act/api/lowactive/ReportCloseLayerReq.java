package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportCloseLayerReq extends AndroidMessage<ReportCloseLayerReq, Builder> {
    public static final ProtoAdapter<ReportCloseLayerReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportCloseLayerReq> CREATOR = null;
    public static final UserGroup DEFAULT_GROUP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _group_value;

    @WireField(adapter = "net.ihago.act.api.lowactive.UserGroup#ADAPTER", tag = 1)
    public final UserGroup group;

    public static final class Builder extends Message.Builder<ReportCloseLayerReq, Builder> {
        private int _group_value;
        public UserGroup group;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._group_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportCloseLayerReq build() {
            return new ReportCloseLayerReq(this.group, this._group_value, super.buildUnknownFields());
        }

        public Builder group(UserGroup r2) {
            this.group = r2;
            if (r2 == UserGroup.UNRECOGNIZED) goto L5;
            this._group_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ReportCloseLayerReq> r0 = ProtoAdapter.newMessageAdapter(ReportCloseLayerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUP = UserGroup.UG_R0;
    }

    public ReportCloseLayerReq(UserGroup r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReportCloseLayerReq(UserGroup r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_GROUP.getValue();
        this.group = r2;
        this._group_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportCloseLayerReq) == true) goto L8;
        return false;
    L8:
        ReportCloseLayerReq r6 = (ReportCloseLayerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.group, r6.group) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._group_value), Integer.valueOf(r6._group_value)) == false) goto L15;
        return true;
    }

    public final int getGroupValue() {
        return this._group_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        UserGroup r2 = this.group;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._group_value;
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
        r0.group = this.group;
        Builder.access$002(r0, this._group_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
