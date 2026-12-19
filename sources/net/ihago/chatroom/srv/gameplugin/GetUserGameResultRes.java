package net.ihago.chatroom.srv.gameplugin;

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
public final class GetUserGameResultRes extends AndroidMessage<GetUserGameResultRes, Builder> {
    public static final ProtoAdapter<GetUserGameResultRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserGameResultRes> CREATOR = null;
    public static final Long DEFAULT_WIN_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.chatroom.srv.gameplugin.HomeRankDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<HomeRankDetail> rank_details;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long win_count;

    public static final class Builder extends Message.Builder<GetUserGameResultRes, Builder> {
        public List<HomeRankDetail> rank_details;
        public Result result;
        public long win_count;

        public Builder() {
            this.rank_details = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserGameResultRes build() {
            return new GetUserGameResultRes(this.result, Long.valueOf(this.win_count), this.rank_details, super.buildUnknownFields());
        }

        public Builder rank_details(List<HomeRankDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.rank_details = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder win_count(Long r3) {
            this.win_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserGameResultRes> r0 = ProtoAdapter.newMessageAdapter(GetUserGameResultRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WIN_COUNT = 0L;
    }

    public GetUserGameResultRes(Result r2, Long r3, List<HomeRankDetail> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserGameResultRes(Result r2, Long r3, List<HomeRankDetail> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.win_count = r3;
        this.rank_details = Internal.immutableCopyOf("rank_details", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserGameResultRes) == true) goto L8;
        return false;
    L8:
        GetUserGameResultRes r6 = (GetUserGameResultRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.win_count, r6.win_count) == false) goto L17;
        if (this.rank_details.equals(r6.rank_details) == false) goto L17;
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
        Long r6 = this.win_count;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.rank_details.hashCode();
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
        r0.win_count = this.win_count.longValue();
        r0.rank_details = Internal.copyOf(this.rank_details);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
