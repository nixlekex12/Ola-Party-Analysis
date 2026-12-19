package com.yy.hiyo.ktvtool.list.songlist;

import androidx.recyclerview.widget.h;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends h.b {
    private List<KTVRoomSongInfo> a;
    private List<KTVRoomSongInfo> b;

    public c(List<KTVRoomSongInfo> r1, List<KTVRoomSongInfo> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areContentsTheSame(int r4, int r5) {
        KTVRoomSongInfo r0 = this.a.get(r4);
        KTVRoomSongInfo r1 = this.b.get(r5);
        if (r4 == 0) goto L26;
        if (r5 == 0) goto L26;
        if (p1.k(r0.getAvatar(), r1.getAvatar()) == true) goto L10;
        return false;
    L10:
        if (p1.k(r0.getNick(), r1.getNick()) == true) goto L13;
        return false;
    L13:
        if (p1.k(r0.getOriginalSinger(), r1.getOriginalSinger()) == true) goto L16;
        return false;
    L16:
        if (p1.k(r0.getSongName(), r1.getSongName()) == true) goto L19;
        return false;
    L19:
        if (r0.getPosition() == r1.getPosition()) goto L22;
        return false;
    L22:
        if (r0.getStatus() == r1.getStatus()) goto L24;
        return false;
    L24:
        return true;
    L26:
        return false;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areItemsTheSame(int r3, int r4) {
        KTVRoomSongInfo r0 = this.a.get(r3);
        KTVRoomSongInfo r5 = this.b.get(r4);
        if (r3 != (this.a.size() - 1)) goto L9;
        if (this.b.size() <= this.a.size()) goto L9;
        return false;
    L9:
        return p1.k(r0.getSongId(), r5.getSongId());
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getNewListSize() {
        List<KTVRoomSongInfo> r0 = this.b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getOldListSize() {
        List<KTVRoomSongInfo> r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }
}
