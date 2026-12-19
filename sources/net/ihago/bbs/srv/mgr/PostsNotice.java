package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PostsNotice extends AndroidMessage<PostsNotice, Builder> {
    public static final ProtoAdapter<PostsNotice> ADAPTER = null;
    public static final Parcelable.Creator<PostsNotice> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_TOPIC_ID = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String topic_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer type;

    public static final class Builder extends Message.Builder<PostsNotice, Builder> {
        public List<String> avatars;
        public String content;
        public String topic_id;
        public int type;

        public Builder() {
            this.avatars = Internal.newMutableList();
        }

        public Builder avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.avatars = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostsNotice build() {
            return new PostsNotice(this.topic_id, this.content, this.avatars, Integer.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder topic_id(String r1) {
            this.topic_id = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PostsNotice> r0 = ProtoAdapter.newMessageAdapter(PostsNotice.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public PostsNotice(String r7, String r8, List<String> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PostsNotice(String r2, String r3, List<String> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.topic_id = r2;
        this.content = r3;
        this.avatars = Internal.immutableCopyOf("avatars", r4);
        this.type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostsNotice) == true) goto L8;
        return false;
    L8:
        PostsNotice r6 = (PostsNotice) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.topic_id, r6.topic_id) == false) goto L19;
        if (Internal.equals(this.content, r6.content) == false) goto L19;
        if (this.avatars.equals(r6.avatars) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.topic_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.avatars.hashCode()) * 37;
        Integer r9 = this.type;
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
        r0.topic_id = this.topic_id;
        r0.content = this.content;
        r0.avatars = Internal.copyOf(this.avatars);
        r0.type = this.type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
