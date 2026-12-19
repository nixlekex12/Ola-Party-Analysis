package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameConfigRes extends AndroidMessage<GetGameConfigRes, Builder> {
    public static final ProtoAdapter<GetGameConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameConfigRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameConfig#ADAPTER", tag = 10)
    public final GameConfig config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> field_icons;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameConfigRes, Builder> {
        public GameConfig config;
        public Map<String, String> field_icons;
        public Result result;

        public Builder() {
            this.field_icons = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameConfigRes build() {
            return new GetGameConfigRes(this.result, this.config, this.field_icons, super.buildUnknownFields());
        }

        public Builder config(GameConfig r1) {
            this.config = r1;
            return this;
        }

        public Builder field_icons(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.field_icons = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetGameConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameConfigRes(Result r2, GameConfig r3, Map<String, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGameConfigRes(Result r2, GameConfig r3, Map<String, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.config = r3;
        this.field_icons = Internal.immutableCopyOf("field_icons", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameConfigRes) == true) goto L8;
        return false;
    L8:
        GetGameConfigRes r6 = (GetGameConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.config, r6.config) == false) goto L17;
        if (this.field_icons.equals(r6.field_icons) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameConfig r6 = this.config;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.field_icons.hashCode();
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
        r0.result = this.result;
        r0.config = this.config;
        r0.field_icons = Internal.copyOf(this.field_icons);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
