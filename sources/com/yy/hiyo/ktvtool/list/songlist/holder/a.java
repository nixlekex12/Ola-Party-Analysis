package com.yy.hiyo.ktvtool.list.songlist.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseItemBinder.ViewHolder<KTVRoomSongInfo> {

    @NotNull
    public static final C1996a b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.songlist.holder.a$a, reason: collision with other inner class name */
    public static final class C1996a {

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.songlist.holder.a$a$a, reason: collision with other inner class name */
        public static final class C1997a extends BaseItemBinder<KTVRoomSongInfo, a> {
            C1997a() {
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_song_list_empty, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a(r5);
            }
        }

        private C1996a() {
        }

        public /* synthetic */ C1996a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<KTVRoomSongInfo, a> a() {
            return new C1997a();
        }
    }

    static {
        b = new C1996a(null);
    }

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(r2);
    }
}
