package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTagListRes extends AndroidMessage<GetTagListRes, Builder> {
    public static final ProtoAdapter<GetTagListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTagListRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagDynamic#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<TagDynamic> dynamic;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String token;

    public static final class Builder extends Message.Builder<GetTagListRes, Builder> {
        public List<TagDynamic> dynamic;
        public Result result;
        public List<Tag> tags;
        public String token;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.dynamic = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTagListRes build() {
            return new GetTagListRes(this.result, this.tags, this.dynamic, this.token, super.buildUnknownFields());
        }

        public Builder dynamic(List<TagDynamic> r1) {
            Internal.checkElementsNotNull(r1);
            this.dynamic = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTagListRes> r0 = ProtoAdapter.newMessageAdapter(GetTagListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTagListRes(Result r7, List<Tag> r8, List<TagDynamic> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetTagListRes(Result r2, List<Tag> r3, List<TagDynamic> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.tags = Internal.immutableCopyOf("tags", r3);
        this.dynamic = Internal.immutableCopyOf("dynamic", r4);
        this.token = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTagListRes) == true) goto L8;
        return false;
    L8:
        GetTagListRes r6 = (GetTagListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.tags.equals(r6.tags) == false) goto L19;
        if (this.dynamic.equals(r6.dynamic) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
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
        int r5 = (((((r1 + r4) * 37) + this.tags.hashCode()) * 37) + this.dynamic.hashCode()) * 37;
        String r6 = this.token;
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
        r0.tags = Internal.copyOf(this.tags);
        r0.dynamic = Internal.copyOf(this.dynamic);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
