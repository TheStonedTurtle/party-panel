package thestonedturtle.partypanel;

import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MemberReorderMenuTest
{
	@Test
	public void movesExistingCardsAndHandlesMembershipChanges() throws Exception
	{
		SwingUtilities.invokeAndWait(() ->
		{
			JPanel members = new JPanel();
			JPanel a = new JPanel();
			JPanel b = new JPanel();
			JPanel c = new JPanel();
			members.add(a);
			members.add(b);
			members.add(c);
			MemberReorderMenu menu = new MemberReorderMenu(members, b);
			JMenuItem up = (JMenuItem) menu.getComponent(0);
			JMenuItem down = (JMenuItem) menu.getComponent(1);
			JMenuItem top = (JMenuItem) menu.getComponent(2);
			JMenuItem bottom = (JMenuItem) menu.getComponent(3);

			menu.firePopupMenuWillBecomeVisible();
			up.doClick(0);
			assertArrayEquals(new JPanel[]{b, a, c}, members.getComponents());
			menu.firePopupMenuWillBecomeVisible();
			assertFalse(up.isEnabled());
			assertFalse(top.isEnabled());
			bottom.doClick(0);
			assertArrayEquals(new JPanel[]{a, c, b}, members.getComponents());
			menu.firePopupMenuWillBecomeVisible();
			assertFalse(down.isEnabled());
			assertFalse(bottom.isEnabled());
			top.doClick(0);
			menu.firePopupMenuWillBecomeVisible();
			down.doClick(0);
			assertArrayEquals(new JPanel[]{a, b, c}, members.getComponents());

			menu.firePopupMenuWillBecomeVisible();
			assertTrue(bottom.isEnabled());
			members.remove(c);
			bottom.doClick(0);
			assertArrayEquals(new JPanel[]{a, b}, members.getComponents());
			members.remove(b);
			up.doClick(0);
			assertArrayEquals(new JPanel[]{a}, members.getComponents());
		});
	}
}
