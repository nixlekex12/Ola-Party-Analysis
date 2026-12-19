package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullTagBoardRes extends AndroidMessage<PullTagBoardRes, Builder> {
    public static final ProtoAdapter<PullTagBoardRes> ADAPTER = null;
    public static final Parcelable.Creator<PullTagBoardRes> CREATOR = null;
    public static final String DEFAULT_JUMP = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<UserInfo> admins;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagBoard#ADAPTER", tag = 10)
    public final TagBoard board;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String jump;

    @WireField(adapter = "common.Page#ADAPTER", tag = 11)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<PullTagBoardRes, Builder> {
        public List<UserInfo> admins;
        public TagBoard board;
        public String jump;
        public Page page;
        public Result result;

        public Builder() {
            this.admins = Internal.newMutableList();
        }

        public Builder admins(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.admins = r1;
            return this;
        }

        public Builder board(TagBoard r1) {
            this.board = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullTagBoardRes build() {
            return new PullTagBoardRes(this.result, this.board, this.page, this.admins, this.jump, super.buildUnknownFields());
        }

        public Builder jump(String r1) {
            this.jump = r1;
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
    }

    static {
        ProtoAdapter<PullTagBoardRes> r0 = ProtoAdapter.newMessageAdapter(PullTagBoardRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PullTagBoardRes(Result r8, TagBoard r9, Page r10, List<UserInfo> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullTagBoardRes(Result r2, TagBoard r3, Page r4, List<UserInfo> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.board = r3;
        this.page = r4;
        this.admins = Internal.immutableCopyOf("admins", r5);
        this.jump = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullTagBoardRes) == true) goto L8;
        return false;
    L8:
        PullTagBoardRes r6 = (PullTagBoardRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.board, r6.board) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.admins.equals(r6.admins) == false) goto L21;
        if (Internal.equals(this.jump, r6.jump) == false) goto L21;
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
        TagBoard r6 = this.board;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.admins.hashCode()) * 37;
        String r12 = this.jump;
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
        r0.board = this.board;
        r0.page = this.page;
        r0.admins = Internal.copyOf(this.admins);
        r0.jump = this.jump;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
