package com.yy.hiyo.im.session;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class DataBinderMapperImpl extends androidx.databinding.e {
    private static final SparseIntArray a = null;

    static {
        SparseIntArray r0 = new SparseIntArray(26);
        a = r0;
        r0.put(R.layout.im_add_friends_entrance, 1);
        r0.put(R.layout.im_add_friends_header_v2, 2);
        r0.put(R.layout.im_bind_contact_header_big, 3);
        r0.put(R.layout.im_bind_fb_header_v2, 4);
        r0.put(R.layout.im_channel_entrace_session_item_v2, 5);
        r0.put(R.layout.im_chat_panel_session_list, 6);
        r0.put(R.layout.im_connect_contact_quiz_enter, 7);
        r0.put(R.layout.im_contact_divider, 8);
        r0.put(R.layout.im_contact_footer, 9);
        r0.put(R.layout.im_contact_time_division, 10);
        r0.put(R.layout.im_contact_title_item, 11);
        r0.put(R.layout.im_contact_user_item, 12);
        r0.put(R.layout.im_create_channel_entrance, 13);
        r0.put(R.layout.im_empty_tips_component, 14);
        r0.put(R.layout.im_friend_item, 15);
        r0.put(R.layout.im_friend_list_component, 16);
        r0.put(R.layout.im_friend_list_page, 17);
        r0.put(R.layout.im_panel_singlechat_session_item, 18);
        r0.put(R.layout.im_search_friend_page, 19);
        r0.put(R.layout.im_search_friend_title_item, 20);
        r0.put(R.layout.im_session_ad_item, 21);
        r0.put(R.layout.im_session_item_stranger, 22);
        r0.put(R.layout.im_session_item_v2, 23);
        r0.put(R.layout.im_session_list, 24);
        r0.put(R.layout.im_session_new_strange, 25);
        r0.put(R.layout.im_session_wemeet_item, 26);
    }

    public DataBinderMapperImpl() {
    }

    @Override // androidx.databinding.e
    public List<androidx.databinding.e> a() {
        ArrayList r0 = new ArrayList(1);
        r0.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return r0;
    }

    @Override // androidx.databinding.e
    public ViewDataBinding b(androidx.databinding.f r2, View r3, int r4) {
        int r5 = a.get(r4);
        if (r5 <= 0) goto L166;
        Object r0 = r3.getTag();
        if (r0 == null) goto L165;
        switch(r5) {
            case 1: goto L159;
            case 2: goto L153;
            case 3: goto L147;
            case 4: goto L141;
            case 5: goto L135;
            case 6: goto L129;
            case 7: goto L123;
            case 8: goto L117;
            case 9: goto L111;
            case 10: goto L105;
            case 11: goto L99;
            case 12: goto L93;
            case 13: goto L87;
            case 14: goto L81;
            case 15: goto L75;
            case 16: goto L69;
            case 17: goto L63;
            case 18: goto L57;
            case 19: goto L51;
            case 20: goto L45;
            case 21: goto L39;
            case 22: goto L33;
            case 23: goto L27;
            case 24: goto L21;
            case 25: goto L15;
            case 26: goto L9;
            default: goto L168;
        };
    L168:
        return null;
    L9:
        if ("layout/im_session_wemeet_item_0".equals(r0) == false) goto L13;
        return new com.yy.hiyo.im.session.databinding.d1(r2, r3);
    L13:
        throw new IllegalArgumentException("The tag for im_session_wemeet_item is invalid. Received: " + r0);
    L15:
        if ("layout/im_session_new_strange_0".equals(r0) == false) goto L19;
        return new com.yy.hiyo.im.session.databinding.b1(r2, r3);
    L19:
        throw new IllegalArgumentException("The tag for im_session_new_strange is invalid. Received: " + r0);
    L21:
        if ("layout/im_session_list_0".equals(r0) == false) goto L25;
        return new com.yy.hiyo.im.session.databinding.z0(r2, r3);
    L25:
        throw new IllegalArgumentException("The tag for im_session_list is invalid. Received: " + r0);
    L27:
        if ("layout/im_session_item_v2_0".equals(r0) == false) goto L31;
        return new com.yy.hiyo.im.session.databinding.x0(r2, r3);
    L31:
        throw new IllegalArgumentException("The tag for im_session_item_v2 is invalid. Received: " + r0);
    L33:
        if ("layout/im_session_item_stranger_0".equals(r0) == false) goto L37;
        return new com.yy.hiyo.im.session.databinding.v0(r2, r3);
    L37:
        throw new IllegalArgumentException("The tag for im_session_item_stranger is invalid. Received: " + r0);
    L39:
        if ("layout/im_session_ad_item_0".equals(r0) == false) goto L43;
        return new com.yy.hiyo.im.session.databinding.t0(r2, r3);
    L43:
        throw new IllegalArgumentException("The tag for im_session_ad_item is invalid. Received: " + r0);
    L45:
        if ("layout/im_search_friend_title_item_0".equals(r0) == false) goto L49;
        return new com.yy.hiyo.im.session.databinding.r0(r2, r3);
    L49:
        throw new IllegalArgumentException("The tag for im_search_friend_title_item is invalid. Received: " + r0);
    L51:
        if ("layout/im_search_friend_page_0".equals(r0) == false) goto L55;
        return new com.yy.hiyo.im.session.databinding.p0(r2, r3);
    L55:
        throw new IllegalArgumentException("The tag for im_search_friend_page is invalid. Received: " + r0);
    L57:
        if ("layout/im_panel_singlechat_session_item_0".equals(r0) == false) goto L61;
        return new com.yy.hiyo.im.session.databinding.n0(r2, r3);
    L61:
        throw new IllegalArgumentException("The tag for im_panel_singlechat_session_item is invalid. Received: " + r0);
    L63:
        if ("layout/im_friend_list_page_0".equals(r0) == false) goto L67;
        return new com.yy.hiyo.im.session.databinding.k0(r2, r3);
    L67:
        throw new IllegalArgumentException("The tag for im_friend_list_page is invalid. Received: " + r0);
    L69:
        if ("layout/im_friend_list_component_0".equals(r0) == false) goto L73;
        return new com.yy.hiyo.im.session.databinding.i0(r2, r3);
    L73:
        throw new IllegalArgumentException("The tag for im_friend_list_component is invalid. Received: " + r0);
    L75:
        if ("layout/im_friend_item_0".equals(r0) == false) goto L79;
        return new com.yy.hiyo.im.session.databinding.g0(r2, r3);
    L79:
        throw new IllegalArgumentException("The tag for im_friend_item is invalid. Received: " + r0);
    L81:
        if ("layout/im_empty_tips_component_0".equals(r0) == false) goto L85;
        return new com.yy.hiyo.im.session.databinding.e0(r2, r3);
    L85:
        throw new IllegalArgumentException("The tag for im_empty_tips_component is invalid. Received: " + r0);
    L87:
        if ("layout/im_create_channel_entrance_0".equals(r0) == false) goto L91;
        return new com.yy.hiyo.im.session.databinding.c0(r2, r3);
    L91:
        throw new IllegalArgumentException("The tag for im_create_channel_entrance is invalid. Received: " + r0);
    L93:
        if ("layout/im_contact_user_item_0".equals(r0) == false) goto L97;
        return new com.yy.hiyo.im.session.databinding.a0(r2, r3);
    L97:
        throw new IllegalArgumentException("The tag for im_contact_user_item is invalid. Received: " + r0);
    L99:
        if ("layout/im_contact_title_item_0".equals(r0) == false) goto L103;
        return new com.yy.hiyo.im.session.databinding.y(r2, r3);
    L103:
        throw new IllegalArgumentException("The tag for im_contact_title_item is invalid. Received: " + r0);
    L105:
        if ("layout/im_contact_time_division_0".equals(r0) == false) goto L109;
        return new com.yy.hiyo.im.session.databinding.w(r2, r3);
    L109:
        throw new IllegalArgumentException("The tag for im_contact_time_division is invalid. Received: " + r0);
    L111:
        if ("layout/im_contact_footer_0".equals(r0) == false) goto L115;
        return new com.yy.hiyo.im.session.databinding.u(r2, r3);
    L115:
        throw new IllegalArgumentException("The tag for im_contact_footer is invalid. Received: " + r0);
    L117:
        if ("layout/im_contact_divider_0".equals(r0) == false) goto L121;
        return new com.yy.hiyo.im.session.databinding.s(r2, r3);
    L121:
        throw new IllegalArgumentException("The tag for im_contact_divider is invalid. Received: " + r0);
    L123:
        if ("layout/im_connect_contact_quiz_enter_0".equals(r0) == false) goto L127;
        return new com.yy.hiyo.im.session.databinding.q(r2, r3);
    L127:
        throw new IllegalArgumentException("The tag for im_connect_contact_quiz_enter is invalid. Received: " + r0);
    L129:
        if ("layout/im_chat_panel_session_list_0".equals(r0) == false) goto L133;
        return new com.yy.hiyo.im.session.databinding.o(r2, r3);
    L133:
        throw new IllegalArgumentException("The tag for im_chat_panel_session_list is invalid. Received: " + r0);
    L135:
        if ("layout/im_channel_entrace_session_item_v2_0".equals(r0) == false) goto L139;
        return new com.yy.hiyo.im.session.databinding.k(r2, r3);
    L139:
        throw new IllegalArgumentException("The tag for im_channel_entrace_session_item_v2 is invalid. Received: " + r0);
    L141:
        if ("layout/im_bind_fb_header_v2_0".equals(r0) == false) goto L145;
        return new com.yy.hiyo.im.session.databinding.i(r2, r3);
    L145:
        throw new IllegalArgumentException("The tag for im_bind_fb_header_v2 is invalid. Received: " + r0);
    L147:
        if ("layout/im_bind_contact_header_big_0".equals(r0) == false) goto L151;
        return new com.yy.hiyo.im.session.databinding.g(r2, r3);
    L151:
        throw new IllegalArgumentException("The tag for im_bind_contact_header_big is invalid. Received: " + r0);
    L153:
        if ("layout/im_add_friends_header_v2_0".equals(r0) == false) goto L157;
        return new com.yy.hiyo.im.session.databinding.e(r2, r3);
    L157:
        throw new IllegalArgumentException("The tag for im_add_friends_header_v2 is invalid. Received: " + r0);
    L159:
        if ("layout/im_add_friends_entrance_0".equals(r0) == false) goto L163;
        return new com.yy.hiyo.im.session.databinding.c(r2, r3);
    L163:
        throw new IllegalArgumentException("The tag for im_add_friends_entrance is invalid. Received: " + r0);
    L165:
        throw new RuntimeException("view must have a tag");
    L166:
        return null;
    }

    @Override // androidx.databinding.e
    public ViewDataBinding c(androidx.databinding.f r2, View[] r3, int r4) {
        if (r3 != null) goto L5;
    L14:
        return null;
    L5:
        if (r3.length == 0) goto L14;
        if (a.get(r4) <= 0) goto L14;
        if (r3[0].getTag() != null) goto L14;
        throw new RuntimeException("view must have a tag");
    }
}
