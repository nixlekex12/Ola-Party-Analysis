package net.ihago.channel.srv.mgr;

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
public final class GetCurrentChannelsRes extends AndroidMessage<GetCurrentChannelsRes, Builder> {
    public static final ProtoAdapter<GetCurrentChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCurrentChannelsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REPEATED, tag = 11)
    public final List<Boolean> isroom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> onlines;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> rids;

    public static final class Builder extends Message.Builder<GetCurrentChannelsRes, Builder> {
        public List<Boolean> isroom;
        public List<Integer> onlines;
        public Result result;
        public List<String> rids;

        public Builder() {
            this.rids = Internal.newMutableList();
            this.isroom = Internal.newMutableList();
            this.onlines = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCurrentChannelsRes build() {
            return new GetCurrentChannelsRes(this.result, this.rids, this.isroom, this.onlines, super.buildUnknownFields());
        }

        public Builder isroom(List<Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.isroom = r1;
            return this;
        }

        public Builder onlines(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.onlines = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCurrentChannelsRes> r0 = ProtoAdapter.newMessageAdapter(GetCurrentChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetCurrentChannelsRes(Result r7, List<String> r8, List<Boolean> r9, List<Integer> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCurrentChannelsRes(Result r2, List<String> r3, List<Boolean> r4, List<Integer> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.rids = Internal.immutableCopyOf("rids", r3);
        this.isroom = Internal.immutableCopyOf("isroom", r4);
        this.onlines = Internal.immutableCopyOf("onlines", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCurrentChannelsRes) == true) goto L8;
        return false;
    L8:
        GetCurrentChannelsRes r6 = (GetCurrentChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.rids.equals(r6.rids) == false) goto L19;
        if (this.isroom.equals(r6.isroom) == false) goto L19;
        if (this.onlines.equals(r6.onlines) == false) goto L19;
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
        int r4 = ((((((r1 + r3) * 37) + this.rids.hashCode()) * 37) + this.isroom.hashCode()) * 37) + this.onlines.hashCode();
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
        r0.rids = Internal.copyOf(this.rids);
        r0.isroom = Internal.copyOf(this.isroom);
        r0.onlines = Internal.copyOf(this.onlines);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
