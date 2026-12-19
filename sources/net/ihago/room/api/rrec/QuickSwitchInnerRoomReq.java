package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QuickSwitchInnerRoomReq extends AndroidMessage<QuickSwitchInnerRoomReq, Builder> {
    public static final ProtoAdapter<QuickSwitchInnerRoomReq> ADAPTER = null;
    public static final Parcelable.Creator<QuickSwitchInnerRoomReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final QuickSwitchPath DEFAULT_PATH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _path_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gid;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "net.ihago.room.api.rrec.QuickSwitchPath#ADAPTER", tag = 2)
    public final QuickSwitchPath path;

    public static final class Builder extends Message.Builder<QuickSwitchInnerRoomReq, Builder> {
        private int _path_value;
        public String gid;
        public Page page;
        public QuickSwitchPath path;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._path_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QuickSwitchInnerRoomReq build() {
            return new QuickSwitchInnerRoomReq(this.page, this.path, this._path_value, this.gid, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder path(QuickSwitchPath r2) {
            this.path = r2;
            if (r2 == QuickSwitchPath.UNRECOGNIZED) goto L5;
            this._path_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<QuickSwitchInnerRoomReq> r0 = ProtoAdapter.newMessageAdapter(QuickSwitchInnerRoomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PATH = QuickSwitchPath.QUICK_SWITCH_UNSPECIFIED;
    }

    public QuickSwitchInnerRoomReq(Page r7, QuickSwitchPath r8, int r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public QuickSwitchInnerRoomReq(Page r2, QuickSwitchPath r3, int r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_PATH.getValue();
        this.page = r2;
        this.path = r3;
        this._path_value = r4;
        this.gid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QuickSwitchInnerRoomReq) == true) goto L8;
        return false;
    L8:
        QuickSwitchInnerRoomReq r6 = (QuickSwitchInnerRoomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.path, r6.path) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._path_value), Integer.valueOf(r6._path_value)) == false) goto L19;
        if (Internal.equals(this.gid, r6.gid) == false) goto L19;
        return true;
    }

    public final int getPathValue() {
        return this._path_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        QuickSwitchPath r6 = this.path;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._path_value) * 37;
        String r9 = this.gid;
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
        r0.page = this.page;
        r0.path = this.path;
        Builder.access$002(r0, this._path_value);
        r0.gid = this.gid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
