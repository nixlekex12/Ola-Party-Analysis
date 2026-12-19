package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;
import pageitem.Banner;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSquareTagEnterRes extends AndroidMessage<GetSquareTagEnterRes, Builder> {
    public static final ProtoAdapter<GetSquareTagEnterRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSquareTagEnterRes> CREATOR = null;
    public static final Boolean DEFAULT_FOLLOW_TAG = null;
    public static final String DEFAULT_NEW_TAG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "pageitem.Banner#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Banner> banner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean follow_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String new_tag;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetSquareTagEnterRes, Builder> {
        public List<Banner> banner;
        public boolean follow_tag;
        public String new_tag;
        public Result result;

        public Builder() {
            this.banner = Internal.newMutableList();
        }

        public Builder banner(List<Banner> r1) {
            Internal.checkElementsNotNull(r1);
            this.banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSquareTagEnterRes build() {
            return new GetSquareTagEnterRes(this.result, this.banner, this.new_tag, Boolean.valueOf(this.follow_tag), super.buildUnknownFields());
        }

        public Builder follow_tag(Boolean r1) {
            this.follow_tag = r1.booleanValue();
            return this;
        }

        public Builder new_tag(String r1) {
            this.new_tag = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSquareTagEnterRes> r0 = ProtoAdapter.newMessageAdapter(GetSquareTagEnterRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FOLLOW_TAG = Boolean.FALSE;
    }

    public GetSquareTagEnterRes(Result r7, List<Banner> r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetSquareTagEnterRes(Result r2, List<Banner> r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.banner = Internal.immutableCopyOf("banner", r3);
        this.new_tag = r4;
        this.follow_tag = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSquareTagEnterRes) == true) goto L8;
        return false;
    L8:
        GetSquareTagEnterRes r6 = (GetSquareTagEnterRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.banner.equals(r6.banner) == false) goto L19;
        if (Internal.equals(this.new_tag, r6.new_tag) == false) goto L19;
        if (Internal.equals(this.follow_tag, r6.follow_tag) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.banner.hashCode()) * 37;
        String r6 = this.new_tag;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.follow_tag;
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
        r0.result = this.result;
        r0.banner = Internal.copyOf(this.banner);
        r0.new_tag = this.new_tag;
        r0.follow_tag = this.follow_tag.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
