package net.ihago.space.ktv.popularity;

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
public final class GetRoomPopRankSimpleInfoRes extends AndroidMessage<GetRoomPopRankSimpleInfoRes, Builder> {
    public static final ProtoAdapter<GetRoomPopRankSimpleInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomPopRankSimpleInfoRes> CREATOR = null;
    public static final String DEFAULT_RANK_DETAIL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String rank_detail;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> user_images;

    public static final class Builder extends Message.Builder<GetRoomPopRankSimpleInfoRes, Builder> {
        public String rank_detail;
        public Result result;
        public List<String> user_images;

        public Builder() {
            this.user_images = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomPopRankSimpleInfoRes build() {
            return new GetRoomPopRankSimpleInfoRes(this.result, this.user_images, this.rank_detail, super.buildUnknownFields());
        }

        public Builder rank_detail(String r1) {
            this.rank_detail = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_images(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_images = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomPopRankSimpleInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomPopRankSimpleInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomPopRankSimpleInfoRes(Result r2, List<String> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRoomPopRankSimpleInfoRes(Result r2, List<String> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.user_images = Internal.immutableCopyOf("user_images", r3);
        this.rank_detail = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomPopRankSimpleInfoRes) == true) goto L8;
        return false;
    L8:
        GetRoomPopRankSimpleInfoRes r6 = (GetRoomPopRankSimpleInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.user_images.equals(r6.user_images) == false) goto L17;
        if (Internal.equals(this.rank_detail, r6.rank_detail) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.user_images.hashCode()) * 37;
        String r6 = this.rank_detail;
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
        r0.user_images = Internal.copyOf(this.user_images);
        r0.rank_detail = this.rank_detail;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
