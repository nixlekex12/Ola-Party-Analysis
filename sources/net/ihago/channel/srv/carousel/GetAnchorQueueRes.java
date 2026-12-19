package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAnchorQueueRes extends AndroidMessage<GetAnchorQueueRes, Builder> {
    public static final ProtoAdapter<GetAnchorQueueRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAnchorQueueRes> CREATOR = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 11)
    public final UserInfo show_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String version;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<UserInfo> wait_anchors;

    public static final class Builder extends Message.Builder<GetAnchorQueueRes, Builder> {
        public Result result;
        public UserInfo show_anchor;
        public String version;
        public List<UserInfo> wait_anchors;

        public Builder() {
            this.wait_anchors = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAnchorQueueRes build() {
            return new GetAnchorQueueRes(this.result, this.version, this.show_anchor, this.wait_anchors, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_anchor(UserInfo r1) {
            this.show_anchor = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }

        public Builder wait_anchors(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.wait_anchors = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAnchorQueueRes> r0 = ProtoAdapter.newMessageAdapter(GetAnchorQueueRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAnchorQueueRes(Result r7, String r8, UserInfo r9, List<UserInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAnchorQueueRes(Result r2, String r3, UserInfo r4, List<UserInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.version = r3;
        this.show_anchor = r4;
        this.wait_anchors = Internal.immutableCopyOf("wait_anchors", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAnchorQueueRes) == true) goto L8;
        return false;
    L8:
        GetAnchorQueueRes r6 = (GetAnchorQueueRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
        if (Internal.equals(this.show_anchor, r6.show_anchor) == false) goto L19;
        if (this.wait_anchors.equals(r6.wait_anchors) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.show_anchor;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.wait_anchors.hashCode();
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
        r0.result = this.result;
        r0.version = this.version;
        r0.show_anchor = this.show_anchor;
        r0.wait_anchors = Internal.copyOf(this.wait_anchors);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
