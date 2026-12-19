package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerGetActInfoRes extends AndroidMessage<ServerGetActInfoRes, Builder> {
    public static final ProtoAdapter<ServerGetActInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetActInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemBanner#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ItemBanner> Banner;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ServerGetActInfoRes, Builder> {
        public List<ItemBanner> Banner;
        public Result result;

        public Builder() {
            this.Banner = Internal.newMutableList();
        }

        public Builder Banner(List<ItemBanner> r1) {
            Internal.checkElementsNotNull(r1);
            this.Banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetActInfoRes build() {
            return new ServerGetActInfoRes(this.result, this.Banner, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetActInfoRes> r0 = ProtoAdapter.newMessageAdapter(ServerGetActInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ServerGetActInfoRes(Result r2, List<ItemBanner> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ServerGetActInfoRes(Result r2, List<ItemBanner> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.Banner = Internal.immutableCopyOf("Banner", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetActInfoRes) == true) goto L8;
        return false;
    L8:
        ServerGetActInfoRes r6 = (ServerGetActInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.Banner.equals(r6.Banner) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.Banner.hashCode();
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
        r0.result = this.result;
        r0.Banner = Internal.copyOf(this.Banner);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
