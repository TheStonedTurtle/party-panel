package thestonedturtle.partypanel;

import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;

class MemberReorderMenu extends JPopupMenu
{
	private final JPanel members;
	private final JPanel member;
	private final JMenuItem up = add("Move up");
	private final JMenuItem down = add("Move down");
	private final JMenuItem top = add("Move to top");
	private final JMenuItem bottom = add("Move to bottom");

	MemberReorderMenu(JPanel members, JPanel member)
	{
		this.members = members;
		this.member = member;
		up.addActionListener(e -> moveTo(members.getComponentZOrder(member) - 1));
		down.addActionListener(e -> moveTo(members.getComponentZOrder(member) + 1));
		top.addActionListener(e -> moveTo(0));
		bottom.addActionListener(e -> moveTo(members.getComponentCount() - 1));
	}

	@Override
	protected void firePopupMenuWillBecomeVisible()
	{
		int index = members.getComponentZOrder(member);
		boolean canMoveDown = index >= 0 && index < members.getComponentCount() - 1;
		up.setEnabled(index > 0);
		top.setEnabled(index > 0);
		down.setEnabled(canMoveDown);
		bottom.setEnabled(canMoveDown);
		super.firePopupMenuWillBecomeVisible();
	}

	private void moveTo(int index)
	{
		// Membership can change while the menu is open.
		if (member.getParent() == members && index >= 0 && index < members.getComponentCount())
		{
			members.setComponentZOrder(member, index);
			members.revalidate();
			members.repaint();
		}
	}
}
