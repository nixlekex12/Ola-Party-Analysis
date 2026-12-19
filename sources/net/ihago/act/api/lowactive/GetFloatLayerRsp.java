package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetFloatLayerRsp extends AndroidMessage<GetFloatLayerRsp, Builder> {
    public static final ProtoAdapter<GetFloatLayerRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetFloatLayerRsp> CREATOR = null;
    public static final UserGroup DEFAULT_GROUP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _group_value;

    @WireField(adapter = "net.ihago.act.api.lowactive.GameInfo#ADAPTER", tag = 3)
    public final GameInfo game;

    @WireField(adapter = "net.ihago.act.api.lowactive.UserGroup#ADAPTER", tag = 2)
    public final UserGroup group;

    @WireField(adapter = "net.ihago.act.api.lowactive.Group0#ADAPTER", tag = 4)
    public final Group0 group_0;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFloatLayerRsp, Builder> {
        private int _group_value;
        public GameInfo game;
        public UserGroup group;
        public Group0 group_0;
        public Result result;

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
        public GetFloatLayerRsp build() {
            return new GetFloatLayerRsp(this.result, this.group, this._group_value, this.game, this.group_0, super.buildUnknownFields());
        }

        public Builder game(GameInfo r1) {
            this.game = r1;
            return this;
        }

        public Builder group(UserGroup r2) {
            this.group = r2;
            if (r2 == UserGroup.UNRECOGNIZED) goto L5;
            this._group_value = r2.getValue();
        L5:
            return this;
        }

        public Builder group_0(Group0 r1) {
            this.group_0 = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFloatLayerRsp> r0 = ProtoAdapter.newMessageAdapter(GetFloatLayerRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUP = UserGroup.UG_R0;
    }

    public GetFloatLayerRsp(Result r8, UserGroup r9, int r10, GameInfo r11, Group0 r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFloatLayerRsp(Result r2, UserGroup r3, int r4, GameInfo r5, Group0 r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_GROUP.getValue();
        this.result = r2;
        this.group = r3;
        this._group_value = r4;
        this.game = r5;
        this.group_0 = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFloatLayerRsp) == true) goto L8;
        return false;
    L8:
        GetFloatLayerRsp r6 = (GetFloatLayerRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.group, r6.group) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._group_value), Integer.valueOf(r6._group_value)) == false) goto L21;
        if (Internal.equals(this.game, r6.game) == false) goto L21;
        if (Internal.equals(this.group_0, r6.group_0) == false) goto L21;
        return true;
    }

    public final int getGroupValue() {
        return this._group_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserGroup r6 = this.group;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._group_value) * 37;
        GameInfo r9 = this.game;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Group0 r12 = this.group_0;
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
        r0.result = this.result;
        r0.group = this.group;
        Builder.access$002(r0, this._group_value);
        r0.game = this.game;
        r0.group_0 = this.group_0;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
