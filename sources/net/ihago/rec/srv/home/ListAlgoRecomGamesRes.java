package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListAlgoRecomGamesRes extends AndroidMessage<ListAlgoRecomGamesRes, Builder> {
    public static final ProtoAdapter<ListAlgoRecomGamesRes> ADAPTER = null;
    public static final Parcelable.Creator<ListAlgoRecomGamesRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.Item#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Item> Items;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String token;

    public static final class Builder extends Message.Builder<ListAlgoRecomGamesRes, Builder> {
        public List<Item> Items;
        public Page page;
        public Result result;
        public String token;

        public Builder() {
            this.Items = Internal.newMutableList();
        }

        public Builder Items(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.Items = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListAlgoRecomGamesRes build() {
            return new ListAlgoRecomGamesRes(this.result, this.page, this.Items, this.token, super.buildUnknownFields());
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
    }

    static {
        ProtoAdapter<ListAlgoRecomGamesRes> r0 = ProtoAdapter.newMessageAdapter(ListAlgoRecomGamesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListAlgoRecomGamesRes(Result r7, Page r8, List<Item> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ListAlgoRecomGamesRes(Result r2, Page r3, List<Item> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.Items = Internal.immutableCopyOf("Items", r4);
        this.token = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListAlgoRecomGamesRes) == true) goto L8;
        return false;
    L8:
        ListAlgoRecomGamesRes r6 = (ListAlgoRecomGamesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.Items.equals(r6.Items) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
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
        int r8 = (((r5 + r7) * 37) + this.Items.hashCode()) * 37;
        String r9 = this.token;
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
        r0.page = this.page;
        r0.Items = Internal.copyOf(this.Items);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
