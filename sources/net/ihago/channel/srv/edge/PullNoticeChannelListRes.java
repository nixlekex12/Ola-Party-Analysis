package net.ihago.channel.srv.edge;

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
public final class PullNoticeChannelListRes extends AndroidMessage<PullNoticeChannelListRes, Builder> {
    public static final ProtoAdapter<PullNoticeChannelListRes> ADAPTER = null;
    public static final Parcelable.Creator<PullNoticeChannelListRes> CREATOR = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.edge.NoticeChannelInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<NoticeChannelInfo> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long page_size;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<PullNoticeChannelListRes, Builder> {
        public List<NoticeChannelInfo> list;
        public long page_size;
        public Result res;
        public String token;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullNoticeChannelListRes build() {
            return new PullNoticeChannelListRes(this.res, this.uids, this.list, this.token, Long.valueOf(this.page_size), super.buildUnknownFields());
        }

        public Builder list(List<NoticeChannelInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullNoticeChannelListRes> r0 = ProtoAdapter.newMessageAdapter(PullNoticeChannelListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PAGE_SIZE = 0L;
    }

    public PullNoticeChannelListRes(Result r8, List<Long> r9, List<NoticeChannelInfo> r10, String r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullNoticeChannelListRes(Result r2, List<Long> r3, List<NoticeChannelInfo> r4, String r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.res = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.list = Internal.immutableCopyOf("list", r4);
        this.token = r5;
        this.page_size = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullNoticeChannelListRes) == true) goto L8;
        return false;
    L8:
        PullNoticeChannelListRes r6 = (PullNoticeChannelListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L21;
        if (this.uids.equals(r6.uids) == false) goto L21;
        if (this.list.equals(r6.list) == false) goto L21;
        if (Internal.equals(this.token, r6.token) == false) goto L21;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.uids.hashCode()) * 37) + this.list.hashCode()) * 37;
        String r6 = this.token;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.page_size;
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
        r0.res = this.res;
        r0.uids = Internal.copyOf(this.uids);
        r0.list = Internal.copyOf(this.list);
        r0.token = this.token;
        r0.page_size = this.page_size.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
