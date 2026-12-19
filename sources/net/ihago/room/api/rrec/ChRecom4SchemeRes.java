package net.ihago.room.api.rrec;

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
public final class ChRecom4SchemeRes extends AndroidMessage<ChRecom4SchemeRes, Builder> {
    public static final ProtoAdapter<ChRecom4SchemeRes> ADAPTER = null;
    public static final Parcelable.Creator<ChRecom4SchemeRes> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String content;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ChRecom4SchemeRes, Builder> {
        public List<RoomTabItem> channel;
        public String content;
        public Result result;

        public Builder() {
            this.channel = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChRecom4SchemeRes build() {
            return new ChRecom4SchemeRes(this.result, this.channel, this.content, super.buildUnknownFields());
        }

        public Builder channel(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channel = r1;
            return this;
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChRecom4SchemeRes> r0 = ProtoAdapter.newMessageAdapter(ChRecom4SchemeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChRecom4SchemeRes(Result r2, List<RoomTabItem> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChRecom4SchemeRes(Result r2, List<RoomTabItem> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.channel = Internal.immutableCopyOf("channel", r3);
        this.content = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChRecom4SchemeRes) == true) goto L8;
        return false;
    L8:
        ChRecom4SchemeRes r6 = (ChRecom4SchemeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.channel.equals(r6.channel) == false) goto L17;
        if (Internal.equals(this.content, r6.content) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.channel.hashCode()) * 37;
        String r6 = this.content;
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
        r0.result = this.result;
        r0.channel = Internal.copyOf(this.channel);
        r0.content = this.content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
