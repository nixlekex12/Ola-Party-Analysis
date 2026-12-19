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
import net.ihago.base.tag.Tag;
import net.ihago.base.tag.Topic;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTopicSqureRes extends AndroidMessage<GetTopicSqureRes, Builder> {
    public static final ProtoAdapter<GetTopicSqureRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTopicSqureRes> CREATOR = null;
    public static final Long DEFAULT_TOPIC_INDEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagDynamic#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<TagDynamic> tag_dynamic;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long topic_index;

    @WireField(adapter = "net.ihago.base.tag.Topic#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Topic> topics;

    public static final class Builder extends Message.Builder<GetTopicSqureRes, Builder> {
        public Page page;
        public Result result;
        public List<TagDynamic> tag_dynamic;
        public List<Tag> tags;
        public long topic_index;
        public List<Topic> topics;

        public Builder() {
            this.topics = Internal.newMutableList();
            this.tags = Internal.newMutableList();
            this.tag_dynamic = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopicSqureRes build() {
            return new GetTopicSqureRes(this.result, this.page, this.topics, Long.valueOf(this.topic_index), this.tags, this.tag_dynamic, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tag_dynamic(List<TagDynamic> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_dynamic = r1;
            return this;
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder topic_index(Long r3) {
            this.topic_index = r3.longValue();
            return this;
        }

        public Builder topics(List<Topic> r1) {
            Internal.checkElementsNotNull(r1);
            this.topics = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopicSqureRes> r0 = ProtoAdapter.newMessageAdapter(GetTopicSqureRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOPIC_INDEX = 0L;
    }

    public GetTopicSqureRes(Result r9, Page r10, List<Topic> r11, Long r12, List<Tag> r13, List<TagDynamic> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTopicSqureRes(Result r2, Page r3, List<Topic> r4, Long r5, List<Tag> r6, List<TagDynamic> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.page = r3;
        this.topics = Internal.immutableCopyOf("topics", r4);
        this.topic_index = r5;
        this.tags = Internal.immutableCopyOf("tags", r6);
        this.tag_dynamic = Internal.immutableCopyOf("tag_dynamic", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopicSqureRes) == true) goto L8;
        return false;
    L8:
        GetTopicSqureRes r6 = (GetTopicSqureRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (this.topics.equals(r6.topics) == false) goto L23;
        if (Internal.equals(this.topic_index, r6.topic_index) == false) goto L23;
        if (this.tags.equals(r6.tags) == false) goto L23;
        if (this.tag_dynamic.equals(r6.tag_dynamic) == false) goto L23;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.topics.hashCode()) * 37;
        Long r9 = this.topic_index;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.tags.hashCode()) * 37) + this.tag_dynamic.hashCode();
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
        r0.page = this.page;
        r0.topics = Internal.copyOf(this.topics);
        r0.topic_index = this.topic_index.longValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.tag_dynamic = Internal.copyOf(this.tag_dynamic);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
