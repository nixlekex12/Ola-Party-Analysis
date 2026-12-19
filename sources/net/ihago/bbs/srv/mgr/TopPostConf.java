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
public final class TopPostConf extends AndroidMessage<TopPostConf, Builder> {
    public static final ProtoAdapter<TopPostConf> ADAPTER = null;
    public static final Parcelable.Creator<TopPostConf> CREATOR = null;
    public static final String DEFAULT_LANG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String lang;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TopPost#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TopPost> top_post;

    public static final class Builder extends Message.Builder<TopPostConf, Builder> {
        public String lang;
        public List<TopPost> top_post;

        public Builder() {
            this.top_post = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TopPostConf build() {
            return new TopPostConf(this.lang, this.top_post, super.buildUnknownFields());
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder top_post(List<TopPost> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_post = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TopPostConf> r0 = ProtoAdapter.newMessageAdapter(TopPostConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TopPostConf(String r2, List<TopPost> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TopPostConf(String r2, List<TopPost> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.lang = r2;
        this.top_post = Internal.immutableCopyOf("top_post", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TopPostConf) == true) goto L8;
        return false;
    L8:
        TopPostConf r6 = (TopPostConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.lang, r6.lang) == false) goto L15;
        if (this.top_post.equals(r6.top_post) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.lang;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.top_post.hashCode();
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
        r0.lang = this.lang;
        r0.top_post = Internal.copyOf(this.top_post);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
