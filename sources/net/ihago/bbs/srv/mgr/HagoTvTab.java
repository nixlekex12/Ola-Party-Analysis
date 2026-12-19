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
public final class HagoTvTab extends AndroidMessage<HagoTvTab, Builder> {
    public static final ProtoAdapter<HagoTvTab> ADAPTER = null;
    public static final Parcelable.Creator<HagoTvTab> CREATOR = null;
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PostInfo> posts;

    public static final class Builder extends Message.Builder<HagoTvTab, Builder> {
        public String name;
        public List<PostInfo> posts;

        public Builder() {
            this.posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HagoTvTab build() {
            return new HagoTvTab(this.name, this.posts, super.buildUnknownFields());
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.posts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HagoTvTab> r0 = ProtoAdapter.newMessageAdapter(HagoTvTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public HagoTvTab(String r2, List<PostInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public HagoTvTab(String r2, List<PostInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.name = r2;
        this.posts = Internal.immutableCopyOf("posts", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HagoTvTab) == true) goto L8;
        return false;
    L8:
        HagoTvTab r6 = (HagoTvTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L15;
        if (this.posts.equals(r6.posts) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.posts.hashCode();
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
        r0.name = this.name;
        r0.posts = Internal.copyOf(this.posts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
