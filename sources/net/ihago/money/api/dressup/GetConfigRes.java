package net.ihago.money.api.dressup;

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
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final String DEFAULT_SELECT_MAN_URL = "";
    public static final String DEFAULT_SELECT_WOMAN_URL = "";
    public static final Integer DEFAULT_SKIN_COLOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<DressItem> default_dress_man;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<DressItem> default_dress_woman;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String select_man_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String select_woman_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer skin_color;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<DressItem> default_dress_man;
        public List<DressItem> default_dress_woman;
        public Result result;
        public String select_man_url;
        public String select_woman_url;
        public int skin_color;

        public Builder() {
            this.default_dress_man = Internal.newMutableList();
            this.default_dress_woman = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.default_dress_man, this.default_dress_woman, Integer.valueOf(this.skin_color), this.select_man_url, this.select_woman_url, super.buildUnknownFields());
        }

        public Builder default_dress_man(List<DressItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.default_dress_man = r1;
            return this;
        }

        public Builder default_dress_woman(List<DressItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.default_dress_woman = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder select_man_url(String r1) {
            this.select_man_url = r1;
            return this;
        }

        public Builder select_woman_url(String r1) {
            this.select_woman_url = r1;
            return this;
        }

        public Builder skin_color(Integer r1) {
            this.skin_color = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SKIN_COLOR = 0;
    }

    public GetConfigRes(Result r9, List<DressItem> r10, List<DressItem> r11, Integer r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, List<DressItem> r3, List<DressItem> r4, Integer r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.default_dress_man = Internal.immutableCopyOf("default_dress_man", r3);
        this.default_dress_woman = Internal.immutableCopyOf("default_dress_woman", r4);
        this.skin_color = r5;
        this.select_man_url = r6;
        this.select_woman_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.default_dress_man.equals(r6.default_dress_man) == false) goto L23;
        if (this.default_dress_woman.equals(r6.default_dress_woman) == false) goto L23;
        if (Internal.equals(this.skin_color, r6.skin_color) == false) goto L23;
        if (Internal.equals(this.select_man_url, r6.select_man_url) == false) goto L23;
        if (Internal.equals(this.select_woman_url, r6.select_woman_url) == false) goto L23;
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
        int r5 = (((((r1 + r4) * 37) + this.default_dress_man.hashCode()) * 37) + this.default_dress_woman.hashCode()) * 37;
        Integer r6 = this.skin_color;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.select_man_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.select_woman_url;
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
        r0.default_dress_man = Internal.copyOf(this.default_dress_man);
        r0.default_dress_woman = Internal.copyOf(this.default_dress_woman);
        r0.skin_color = this.skin_color.intValue();
        r0.select_man_url = this.select_man_url;
        r0.select_woman_url = this.select_woman_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
