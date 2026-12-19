package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Topic;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTopicAndPageRes extends AndroidMessage<GetTopicAndPageRes, Builder> {
    public static final ProtoAdapter<GetTopicAndPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTopicAndPageRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PageItem#ADAPTER", tag = 12)
    public final PageItem hot_tag;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PageItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PageItem> items;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "net.ihago.base.tag.Topic#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Topic> topics;

    public static final class Builder extends Message.Builder<GetTopicAndPageRes, Builder> {
        public PageItem hot_tag;
        public List<PageItem> items;
        public Page page;
        public Result result;
        public String token;
        public List<Topic> topics;

        public Builder() {
            this.topics = Internal.newMutableList();
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopicAndPageRes build() {
            return new GetTopicAndPageRes(this.result, this.page, this.token, this.topics, this.items, this.hot_tag, super.buildUnknownFields());
        }

        public Builder hot_tag(PageItem r1) {
            this.hot_tag = r1;
            return this;
        }

        public Builder items(List<PageItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder topics(List<Topic> r1) {
            Internal.checkElementsNotNull(r1);
            this.topics = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopicAndPageRes> r0 = ProtoAdapter.newMessageAdapter(GetTopicAndPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTopicAndPageRes(Result r9, Page r10, String r11, List<Topic> r12, List<PageItem> r13, PageItem r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTopicAndPageRes(Result r2, Page r3, String r4, List<Topic> r5, List<PageItem> r6, PageItem r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.page = r3;
        this.token = r4;
        this.topics = Internal.immutableCopyOf("topics", r5);
        this.items = Internal.immutableCopyOf("items", r6);
        this.hot_tag = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopicAndPageRes) == true) goto L8;
        return false;
    L8:
        GetTopicAndPageRes r6 = (GetTopicAndPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.token, r6.token) == false) goto L23;
        if (this.topics.equals(r6.topics) == false) goto L23;
        if (this.items.equals(r6.items) == false) goto L23;
        if (Internal.equals(this.hot_tag, r6.hot_tag) == false) goto L23;
        return true;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.topics.hashCode()) * 37) + this.items.hashCode()) * 37;
        PageItem r12 = this.hot_tag;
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
        r0.page = this.page;
        r0.token = this.token;
        r0.topics = Internal.copyOf(this.topics);
        r0.items = Internal.copyOf(this.items);
        r0.hot_tag = this.hot_tag;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
