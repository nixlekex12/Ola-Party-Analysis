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
import net.ihago.bbs.srv.game.UserData;
import net.ihago.bbs.srv.game.VideoData;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGameVideoPageRes extends AndroidMessage<GetGameVideoPageRes, Builder> {
    public static final ProtoAdapter<GetGameVideoPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameVideoPageRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.game.VideoData#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<VideoData> list;

    @WireField(adapter = "common.Page#ADAPTER", tag = 14)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.game.UserData#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<UserData> rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 13)
    public final Tag tag;

    @WireField(adapter = "net.ihago.bbs.srv.game.UserData#ADAPTER", tag = 12)
    public final UserData user;

    public static final class Builder extends Message.Builder<GetGameVideoPageRes, Builder> {
        public List<VideoData> list;
        public Page page;
        public List<UserData> rank;
        public Result result;
        public Tag tag;
        public UserData user;

        public Builder() {
            this.list = Internal.newMutableList();
            this.rank = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameVideoPageRes build() {
            return new GetGameVideoPageRes(this.result, this.list, this.rank, this.user, this.tag, this.page, super.buildUnknownFields());
        }

        public Builder list(List<VideoData> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder rank(List<UserData> r1) {
            Internal.checkElementsNotNull(r1);
            this.rank = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tag(Tag r1) {
            this.tag = r1;
            return this;
        }

        public Builder user(UserData r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameVideoPageRes> r0 = ProtoAdapter.newMessageAdapter(GetGameVideoPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameVideoPageRes(Result r9, List<VideoData> r10, List<UserData> r11, UserData r12, Tag r13, Page r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetGameVideoPageRes(Result r2, List<VideoData> r3, List<UserData> r4, UserData r5, Tag r6, Page r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.rank = Internal.immutableCopyOf("rank", r4);
        this.user = r5;
        this.tag = r6;
        this.page = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameVideoPageRes) == true) goto L8;
        return false;
    L8:
        GetGameVideoPageRes r6 = (GetGameVideoPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.list.equals(r6.list) == false) goto L23;
        if (this.rank.equals(r6.rank) == false) goto L23;
        if (Internal.equals(this.user, r6.user) == false) goto L23;
        if (Internal.equals(this.tag, r6.tag) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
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
        int r5 = (((((r1 + r4) * 37) + this.list.hashCode()) * 37) + this.rank.hashCode()) * 37;
        UserData r6 = this.user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Tag r9 = this.tag;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Page r12 = this.page;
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
        r0.list = Internal.copyOf(this.list);
        r0.rank = Internal.copyOf(this.rank);
        r0.user = this.user;
        r0.tag = this.tag;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
